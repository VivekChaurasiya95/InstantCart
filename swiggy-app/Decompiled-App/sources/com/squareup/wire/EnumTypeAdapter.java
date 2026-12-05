package com.squareup.wire;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.squareup.wire.WireEnum;
import com.squareup.wire.internal.EnumJsonFormatter;
import defpackage.w;
import java.io.IOException;
import java.lang.Enum;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0012\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u0002*\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0004B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u000eJ\u0015\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u0011H\u0016¢\u0006\u0002\u0010\u0012R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/squareup/wire/EnumTypeAdapter;", "E", "", "Lcom/squareup/wire/WireEnum;", "Lcom/google/gson/TypeAdapter;", "enumJsonFormatter", "Lcom/squareup/wire/internal/EnumJsonFormatter;", "<init>", "(Lcom/squareup/wire/internal/EnumJsonFormatter;)V", "write", "", "out", "Lcom/google/gson/stream/JsonWriter;", "value", "(Lcom/google/gson/stream/JsonWriter;Ljava/lang/Enum;)V", "read", "input", "Lcom/google/gson/stream/JsonReader;", "(Lcom/google/gson/stream/JsonReader;)Ljava/lang/Enum;", "wire-gson-support"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class EnumTypeAdapter<E extends Enum<E> & WireEnum> extends TypeAdapter<E> {

    @NotNull
    private final EnumJsonFormatter<E> enumJsonFormatter;

    public EnumTypeAdapter(@NotNull EnumJsonFormatter<E> enumJsonFormatter) {
        enumJsonFormatter.getClass();
        this.enumJsonFormatter = enumJsonFormatter;
    }

    /* JADX WARN: Incorrect return type in method signature: (Lcom/google/gson/stream/JsonReader;)TE; */
    @Override // com.google.gson.TypeAdapter
    @NotNull
    /* JADX INFO: renamed from: read */
    public Enum read2(@NotNull JsonReader input) throws IOException {
        input.getClass();
        String path = input.getPath();
        path.getClass();
        String strNextString = input.nextString();
        EnumJsonFormatter<E> enumJsonFormatter = this.enumJsonFormatter;
        strNextString.getClass();
        Enum r2 = (Enum) enumJsonFormatter.fromString(strNextString);
        if (r2 != null) {
            return r2;
        }
        kotlinx.io.a.B(w.n("Unexpected ", strNextString, " at path ", path));
        return null;
    }

    /* JADX WARN: Incorrect types in method signature: (Lcom/google/gson/stream/JsonWriter;TE;)V */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.gson.TypeAdapter
    public void write(@NotNull JsonWriter out, @NotNull Enum value) throws IOException {
        out.getClass();
        value.getClass();
        Object stringOrNumber = this.enumJsonFormatter.toStringOrNumber((WireEnum) value);
        if (stringOrNumber instanceof Number) {
            out.value((Number) stringOrNumber);
        } else {
            out.value(stringOrNumber.toString());
        }
    }
}
