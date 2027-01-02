package ruina.cards.EGO.act3;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.LoseHPAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.vfx.combat.StrikeEffect;
import ruina.cards.EGO.AbstractEgoCard;
import ruina.monsters.AbstractRuinaMonster;
import ruina.monsters.act3.JudgementBird;

import static ruina.RuinaMod.makeID;
import static ruina.util.Wiz.atb;
import static ruina.util.Wiz.monsterList;

public class Justitia extends AbstractEgoCard {
    public final static String ID = makeID(Justitia.class.getSimpleName());

    public static final int KILL_THRESHOLD = 30;
    public static final int HP_LOSS = 11;

    public Justitia() {
        super(ID, 1, CardType.SKILL, CardTarget.ALL_ENEMY);
        magicNumber = baseMagicNumber = HP_LOSS;
        isEthereal = true;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        for (AbstractMonster monster : monsterList()) {
            atb(new AbstractGameAction() {
                @Override
                public void update() {
                    float hpThreshold = (float)KILL_THRESHOLD / 100;
                    if (monster.currentHealth <= monster.maxHealth * hpThreshold) {
                        AbstractRuinaMonster.playSound("JudgementDing");
                        JudgementBird.judgementVfx();
                        atb(new AbstractGameAction() {
                            @Override
                            public void update() {
                                monster.currentHealth = 0;
                                monster.healthBarUpdatedEvent();
                                monster.useStaggerAnimation();
                                AbstractDungeon.effectList.add(new StrikeEffect(monster, monster.hb.cX, monster.hb.cY, 999));
                                monster.damage(new DamageInfo(null, 0, DamageInfo.DamageType.HP_LOSS));
                                this.isDone = true;
                            }
                        });
                    } else {
                        atb(new DamageAction(monster, new DamageInfo(p, magicNumber, DamageInfo.DamageType.HP_LOSS), AbstractGameAction.AttackEffect.POISON));
                    }
                    this.isDone = true;
                }
            });
        }
    }

    @Override
    public void upp() {
        isEthereal = false;
    }
}