package com.swiggy.lynx.plugin.core.showheader;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/swiggy/lynx/plugin/core/showheader/TitleAlignmentEnum;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "CENTRE", "LEFT", "RIGHT", "INVALID", "lynx_release"}, k = 1, mv = {1, 7, 1}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum TitleAlignmentEnum {
    CENTRE("CENTER"),
    LEFT("LEFT"),
    RIGHT("RIGHT"),
    INVALID("INVALID");


    @NotNull
    private final String value;

    TitleAlignmentEnum(String str) {
        this.value = str;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
