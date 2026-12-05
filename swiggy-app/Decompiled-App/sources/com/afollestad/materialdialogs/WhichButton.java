package com.afollestad.materialdialogs;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/afollestad/materialdialogs/WhichButton;", "", "", FirebaseAnalytics.Param.INDEX, "<init>", "(Ljava/lang/String;II)V", "I", "getIndex", "()I", "Companion", "com/afollestad/materialdialogs/k", "POSITIVE", "NEGATIVE", "NEUTRAL", "core"}, k = 1, mv = {1, 4, 0})
public enum WhichButton {
    POSITIVE(0),
    NEGATIVE(1),
    NEUTRAL(2);

    public static final k Companion = new k();
    private final int index;

    WhichButton(int i2) {
        this.index = i2;
    }

    public final int getIndex() {
        return this.index;
    }
}
