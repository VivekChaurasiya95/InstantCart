package com.moengage.core.internal.model.storage;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.enums.b;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000f\b\u0080\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/moengage/core/internal/model/storage/SupportedEncryptionDataType;", "", "", "id", "<init>", "(Ljava/lang/String;II)V", "I", "getId", "()I", "Companion", "com/moengage/core/internal/model/storage/a", "STRING", "STRING_SET", "INT", "FLOAT", "LONG", "BOOLEAN", "core_defaultRelease"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum SupportedEncryptionDataType {
    STRING(0),
    STRING_SET(1),
    INT(2),
    FLOAT(3),
    LONG(4),
    BOOLEAN(5);


    @NotNull
    private static final Map<Integer, SupportedEncryptionDataType> map;
    private final int id;
    private static final /* synthetic */ kotlin.enums.a $ENTRIES = b.a(values());

    @NotNull
    public static final a Companion = new a();

    static {
        kotlin.enums.a entries = getEntries();
        int iA = o0.a(b0.q(entries, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA < 16 ? 16 : iA);
        for (Object obj : entries) {
            linkedHashMap.put(Integer.valueOf(((SupportedEncryptionDataType) obj).id), obj);
        }
        map = linkedHashMap;
    }

    SupportedEncryptionDataType(int i2) {
        this.id = i2;
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public final int getId() {
        return this.id;
    }
}
