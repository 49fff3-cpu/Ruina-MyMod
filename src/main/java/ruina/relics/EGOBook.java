package ruina.relics;

import ruina.actions.ChooseEgoCardRewardAction;
import ruina.cards.EGO.AbstractEgoCard;

import static ruina.RuinaMod.makeID;
import static ruina.util.Wiz.atb;

public class EGOBook extends AbstractEasyRelic {
    public static final String ID = makeID(EGOBook.class.getSimpleName());

    public EGOBook() {
        super(ID, RelicTier.SPECIAL, LandingSound.MAGICAL);
    }

    @Override
    public void onEquip() {
        this.flash();
        atb(new ChooseEgoCardRewardAction(AbstractEgoCard.getRandomEgoCards(3)));
    }

    @Override
    public String getUpdatedDescription() {
        return DESCRIPTIONS[0];
    }
}
