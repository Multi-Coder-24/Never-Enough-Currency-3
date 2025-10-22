package org.multicoder.nec3.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import org.multicoder.nec3.util.CurrencyFormattings;

public record NEC3Account(float Balance){
    public static Codec<NEC3Account> CODEC = RecordCodecBuilder.create(instance -> instance.group(Codec.FLOAT.fieldOf("Balance").forGetter(NEC3Account::Balance)).apply(instance, NEC3Account::new));

    public static PacketCodec<ByteBuf,NEC3Account> PACKET_CODEC = PacketCodecs.codec(CODEC);

    public static NEC3Account DEFAULT = new NEC3Account(0.0f);

    public NEC3Account clear(){
        return DEFAULT;
    }
    public NEC3Account Deposit(float amount){
        float balance = Balance();
        balance = CurrencyFormattings.ApplyFormatting(balance + amount);
        return new NEC3Account(balance);
    }
    public Object[] Withdraw(float amount){
        float balance = Balance();
        if(balance >= amount){
            balance = CurrencyFormattings.ApplyFormatting(balance - amount);
            return new Object[] {new NEC3Account(balance),true};
        }
        return new Object[] {new NEC3Account(balance),false};
    }
    public NEC3Account Payee(float amount){
        float balance = Balance();
        balance = CurrencyFormattings.ApplyFormatting(balance + amount);
        return new NEC3Account(balance);
    }
    public Object[] Payor(float amount){
        float balance = Balance();
        if(balance >= amount){
            balance = CurrencyFormattings.ApplyFormatting(balance - amount);
            return new Object[] {new NEC3Account(balance),true};
        }
        return new Object[] {new NEC3Account(balance),false};
    }

}
