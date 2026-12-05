package com.moengage.core.internal.storage.database;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24589a;
    public final /* synthetic */ f b;

    public /* synthetic */ e(f fVar, int i2) {
        this.f24589a = i2;
        this.b = fVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        StringBuilder sb;
        String str;
        int i2 = this.f24589a;
        String str2 = " portUserAttributeUniqueId() : ";
        f fVar = this.b;
        switch (i2) {
            case 0:
                sb = new StringBuilder();
                str = fVar.f24591c;
                str2 = " upgradeToVersion5() : ";
                break;
            case 1:
                sb = new StringBuilder();
                str = fVar.f24591c;
                str2 = " upgradeToVersion5() ";
                break;
            case 2:
                sb = new StringBuilder();
                str = fVar.f24591c;
                break;
            case 3:
                sb = new StringBuilder();
                str = fVar.f24591c;
                break;
            case 4:
                sb = new StringBuilder();
                str = fVar.f24591c;
                str2 = " addCampaignTagColumnIfRequired() : ";
                break;
            case 5:
                sb = new StringBuilder();
                str = fVar.f24591c;
                str2 = " upgradeToVersion7() : ";
                break;
            case 6:
                sb = new StringBuilder();
                str = fVar.f24591c;
                str2 = " upgradeToVersion7() ";
                break;
            default:
                sb = new StringBuilder();
                str = fVar.f24591c;
                str2 = " upgradeToVersion9() : ";
                break;
        }
        return l.v(sb, str, str2);
    }
}
