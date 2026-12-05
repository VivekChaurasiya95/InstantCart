package com.bumptech.glide.load.engine.bitmap_recycle;

/* JADX INFO: loaded from: classes.dex */
public final class g extends androidx.compose.ui.modifier.b {
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(int i2) {
        super(1);
        this.b = i2;
    }

    public final j a0() {
        switch (this.b) {
            case 0:
                return new f(this);
            default:
                return new l(this);
        }
    }
}
