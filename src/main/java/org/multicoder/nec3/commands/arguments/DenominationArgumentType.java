package org.multicoder.nec3.commands.arguments;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.minecraft.command.argument.EnumArgumentType;

import net.minecraft.text.Text;
import org.multicoder.nec3.util.Denomination;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;

public class DenominationArgumentType implements ArgumentType<Denomination> {
    public static final DynamicCommandExceptionType INVALID_ENUM = new DynamicCommandExceptionType(o -> Text.translatable("argument.denomination_invalid",o));

    public static DenominationArgumentType denomination() {
        return new DenominationArgumentType();
    }
    @Override
    public Collection<String> getExamples() {
        return List.of("PENNY","NICKEL","DIME","QUARTER","ONE","FIVE","TEN","TWENTY","FIFTY","ONE_HUNDRED","FIVE_HUNDRED");
    }

    @Override
    public Denomination parse(StringReader stringReader) throws CommandSyntaxException {

        int beginning = stringReader.getCursor();
        String name = stringReader.readString();
        try{
            Denomination denomination = Arrays.stream(Denomination.values()).filter(x ->{System.out.println(x.asString());System.out.println(name);return x.asString().equals(name);}).findFirst().get();
            return denomination;
        }
        catch (Exception e){
            stringReader.setCursor(beginning);
            throw INVALID_ENUM.createWithContext(stringReader,e.getMessage());
        }
    }

    @Override
    public <S> Denomination parse(StringReader reader, S source) throws CommandSyntaxException {
        return this.parse(reader);
    }
}
