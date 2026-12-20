package ruina.cards.EGO.act1;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.actions.common.ExhaustSpecificCardAction;
import com.megacrit.cardcrawl.actions.common.GainEnergyAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.DexterityPower;
import com.megacrit.cardcrawl.powers.StrengthPower;
import ruina.cards.EGO.AbstractEgoCard;

import java.util.ArrayList;

import static ruina.RuinaMod.makeID;
import static ruina.util.Wiz.adp;
import static ruina.util.Wiz.atb;

public class Regret extends AbstractEgoCard {
    public final static String ID = makeID(Regret.class.getSimpleName());
    public static final int DAMAGE = 13;
    public static final int UP_DAMAGE = 3;

    public Regret() {
        super(ID, 2, CardType.ATTACK, CardTarget.ENEMY);
        damage = baseDamage = DAMAGE;
        selfRetain = true;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        dmg(m, AbstractGameAction.AttackEffect.BLUNT_HEAVY);
        ArrayList<AbstractCard> cardsToExhaust = new ArrayList<>();
        for (AbstractCard card : adp().hand.group) {
            if (card.type == CardType.STATUS || card.color == CardColor.CURSE || card.type == CardType.CURSE) {
                cardsToExhaust.add(card);
            }
        }

        int exhaustedCount = cardsToExhaust.size();
        for (AbstractCard card : cardsToExhaust) {
            atb(new ExhaustSpecificCardAction(card, adp().hand));
        }
        if (exhaustedCount > 0) {
            atb(new ApplyPowerAction(p, p, new StrengthPower(p, exhaustedCount), exhaustedCount));
            atb(new ApplyPowerAction(p, p, new DexterityPower(p, exhaustedCount), exhaustedCount));
            atb(new GainEnergyAction(exhaustedCount));
            atb(new DrawCardAction(p, exhaustedCount));
        }
    }

    @Override
    public void upp() { upgradeDamage(UP_DAMAGE); }
}