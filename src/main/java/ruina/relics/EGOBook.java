package ruina.relics;

import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.screens.CardRewardScreen;
import ruina.actions.ExhaustRandomCurseInHandAction;
import ruina.cards.EGO.AbstractEgoCard;

import static ruina.RuinaMod.makeID;

public class EGOBook extends AbstractEasyRelic {
    public static final String ID = makeID(EGOBook.class.getSimpleName());

    public EGOBook() {
        super(ID, RelicTier.SPECIAL, LandingSound.MAGICAL);
    }

    @Override
    public void onEquip() {
        this.flash();
        AbstractDungeon.cardRewardScreen.open(AbstractEgoCard.getRandomEgoCards(3), null, CardRewardScreen.TEXT[1]);
    }

    @Override
    public void onPlayerEndTurn() {
        AbstractDungeon.actionManager.addToBottom(new ExhaustRandomCurseInHandAction(this));
    }

    @Override
    public String getUpdatedDescription() {
        return DESCRIPTIONS[0];
    }
}
