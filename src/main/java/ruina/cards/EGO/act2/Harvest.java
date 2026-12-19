package ruina.cards.EGO.act2;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.vfx.GainGoldTextEffect;
import com.megacrit.cardcrawl.vfx.RainingGoldEffect;
import ruina.cards.EGO.AbstractEgoCard;

import static ruina.RuinaMod.makeID;
import static ruina.util.Wiz.atb;

public class Harvest extends AbstractEgoCard {
    public final static String ID = makeID(Harvest.class.getSimpleName());

    public static final int DAMAGE = 20;
    public static final int UP_DAMAGE = 10;
    private static final int MAX_HP_GAIN = 3;
    private static final int UP_MAX_HP_GAIN = 1;
    private static final int GOLD_GAIN = 10;
    private static final int UP_GOLD_GAIN = 5;

    public Harvest() {
        super(ID, 2, CardType.ATTACK, CardTarget.ENEMY);
        baseDamage = DAMAGE;
        magicNumber = baseMagicNumber = MAX_HP_GAIN;
        secondMagicNumber = baseSecondMagicNumber = GOLD_GAIN;
        exhaust = true;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        dmg(m, AbstractGameAction.AttackEffect.SLASH_HEAVY);
        atb(new AbstractGameAction() {
            @Override
            public void update() {
                if ((m.isDying || m.isDead || m.currentHealth <= 0) && !m.halfDead) {
                    p.increaseMaxHp(magicNumber, true);
                    AbstractDungeon.effectList.add(new RainingGoldEffect(secondMagicNumber));
                    p.gainGold(secondMagicNumber);
                    AbstractDungeon.effectList.add(new GainGoldTextEffect(secondMagicNumber));
                }
                isDone = true;
            }
        });
    }

    @Override
    public void upp() {
        upgradeDamage(UP_DAMAGE);
        upgradeMagicNumber(UP_MAX_HP_GAIN);
        upgradeSecondMagic(UP_GOLD_GAIN);
    }
}