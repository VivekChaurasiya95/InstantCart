package com.airbnb.lottie.model.content;

import com.airbnb.lottie.LottieFeatureFlag;
import com.airbnb.lottie.x;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MergePaths$MergePathsMode f14375a;
    public final boolean b;

    public h(String str, MergePaths$MergePathsMode mergePaths$MergePathsMode, boolean z) {
        this.f14375a = mergePaths$MergePathsMode;
        this.b = z;
    }

    @Override // com.airbnb.lottie.model.content.b
    public final com.airbnb.lottie.animation.content.d a(x xVar, com.airbnb.lottie.j jVar, com.airbnb.lottie.model.layer.b bVar) {
        if (((HashSet) xVar.o.b).contains(LottieFeatureFlag.MergePathsApi19)) {
            return new com.airbnb.lottie.animation.content.n(this);
        }
        com.airbnb.lottie.utils.d.b("Animation contains merge paths but they are disabled.");
        return null;
    }

    public final String toString() {
        return "MergePaths{mode=" + this.f14375a + '}';
    }
}
