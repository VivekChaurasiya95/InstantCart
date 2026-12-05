package com.airbnb.lottie.model.animatable;

import androidx.compose.foundation.lazy.layout.v0;
import com.airbnb.lottie.animation.keyframe.i;
import com.airbnb.lottie.animation.keyframe.m;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends v0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f14317c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(List list, int i2) {
        super(list, 1);
        this.f14317c = i2;
    }

    @Override // com.airbnb.lottie.model.animatable.f
    public final com.airbnb.lottie.animation.keyframe.e c() {
        switch (this.f14317c) {
            case 0:
                return new com.airbnb.lottie.animation.keyframe.f((List) this.b, 0);
            case 1:
                return new i((List) this.b, 0);
            case 2:
                return new com.airbnb.lottie.animation.keyframe.f((List) this.b, 1);
            case 3:
                return new i((List) this.b, 1);
            case 4:
                return new i((List) this.b, 2);
            case 5:
                return new m((List) this.b);
            default:
                return new com.airbnb.lottie.animation.keyframe.f((List) this.b, 2);
        }
    }
}
