package ruina.cards.EGO.act2;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ModifyDamageAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import ruina.actions.CallbackExhaustAction;
import ruina.cardmods.BlockUpMod;
import basemod.helpers.CardModifierManager;
import ruina.cards.EGO.AbstractEgoCard;
import ruina.vfx.BloodSplatter;

import java.util.ArrayList;
import java.util.function.Consumer;

import static ruina.RuinaMod.makeID;
import static ruina.util.Wiz.atb;
import static ruina.util.Wiz.block;

public class Lumber extends AbstractEgoCard {
    public final static String ID = makeID(Lumber.class.getSimpleName());

    public static final int DAMAGE = 7;
    public static final int BLOCK = 7;
    public static final int EXHAUST = 2;

    public Lumber() {
        super(ID, 1, CardType.ATTACK, CardTarget.ENEMY);
        baseDamage = DAMAGE;
        baseBlock = BLOCK;
        magicNumber = baseMagicNumber = EXHAUST;
        shuffleBackIntoDrawPile = true;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        atb(new AbstractGameAction() {
            @Override
            public void update() {
                for (int j = 0; j < 6; j++)  {AbstractDungeon.effectsQueue.add(new BloodSplatter(0.5F)); }
                isDone = true;
            }
        });
        dmg(m, AbstractGameAction.AttackEffect.SLASH_HEAVY);
        block(p, block);

        AbstractCard thisCard = this;
        Consumer<ArrayList<AbstractCard>> consumer = abstractCards -> {
            for (AbstractCard card : abstractCards) {
                if (card.type == CardType.ATTACK) {
                    if (card.baseDamage > 0) {
                        atb(new ModifyDamageAction(thisCard.uuid, card.baseDamage));
                    }
                } else if (card.type == CardType.SKILL) {
                    if (card.baseBlock > 0) {
                        CardModifierManager.addModifier(thisCard, new BlockUpMod(card.baseBlock));
                    }
                }
            }
        };
        atb(new CallbackExhaustAction(magicNumber, false, true, true, consumer));
    }

    @Override
    public void upp() {
        selfRetain = true;
    }
}