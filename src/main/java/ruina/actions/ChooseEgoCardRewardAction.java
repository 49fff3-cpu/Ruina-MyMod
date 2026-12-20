package ruina.actions;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.screens.CardRewardScreen;
import com.megacrit.cardcrawl.unlock.UnlockTracker;
import com.megacrit.cardcrawl.vfx.cardManip.ShowCardAndObtainEffect;

import java.util.ArrayList;

public class ChooseEgoCardRewardAction extends AbstractGameAction {
    private final ArrayList<AbstractCard> cards;
    private boolean retrievingCard;

    public ChooseEgoCardRewardAction(ArrayList<AbstractCard> cards) {
        this.cards = cards;
        this.actionType = ActionType.CARD_MANIPULATION;
        this.duration = Settings.ACTION_DUR_FAST;
    }

    @Override
    public void update() {
        if (this.duration == Settings.ACTION_DUR_FAST) {
            AbstractDungeon.cardRewardScreen.customCombatOpen(cards, CardRewardScreen.TEXT[1], false);
            for (AbstractCard card : AbstractDungeon.cardRewardScreen.rewardGroup) {
                UnlockTracker.markCardAsSeen(card.cardID);
            }
            this.tickDuration();
            return;
        }

        if (!retrievingCard) {
            AbstractCard selectedCard = AbstractDungeon.cardRewardScreen.discoveryCard;
            if (selectedCard != null) {
                selectedCard = selectedCard.makeStatEquivalentCopy();
                AbstractDungeon.effectList.add(new ShowCardAndObtainEffect(
                        selectedCard,
                        Settings.WIDTH / 2.0F,
                        Settings.HEIGHT / 2.0F));
                AbstractDungeon.cardRewardScreen.discoveryCard = null;
            }
            retrievingCard = true;
        }
        this.tickDuration();
    }
}
