package ruina.cards.EGO.act1;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.animations.VFXAction;
import com.megacrit.cardcrawl.actions.common.RemoveSpecificPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.AbstractPower;
import com.megacrit.cardcrawl.vfx.WallopEffect;
import ruina.cards.EGO.AbstractEgoCard;
import ruina.util.Wiz;

import java.util.ArrayList;

import static ruina.RuinaMod.makeID;
import static ruina.util.Wiz.*;

public class Forgotten extends AbstractEgoCard {
    public final static String ID = makeID(Forgotten.class.getSimpleName());
    public static final int DAMAGE = 12;
    private static final int UP_DAMAGE = 3;
    public static final int BLOCK = 12;
    private static final int UP_BLOCK = 3;

    public Forgotten() {
        super(ID, 2, CardType.ATTACK, CardTarget.ENEMY);
        baseDamage = DAMAGE;
        baseBlock = BLOCK;
        exhaust = true;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        Wiz.block(adp(), block);
        atb(new VFXAction(new WallopEffect(damage, m.hb.cX, m.hb.cY)));
        ArrayList<AbstractPower> buffs = new ArrayList<>();
        for (AbstractPower power : m.powers) {
            if (power.type == AbstractPower.PowerType.BUFF) {
                buffs.add(power);
            }
        }
        if (!buffs.isEmpty()) {
            AbstractPower buff = buffs.get(AbstractDungeon.cardRandomRng.random(buffs.size() - 1));
            atb(new RemoveSpecificPowerAction(m, p, buff));
        }
        dmg(m, AbstractGameAction.AttackEffect.BLUNT_HEAVY);
    }

    @Override
    public void upp() {
        upgradeDamage(UP_DAMAGE);
        upgradeBlock(UP_BLOCK);
    }
}