package com.moengage.core.internal.storage.database;

import androidx.camera.camera2.internal.l;
import com.google.mlkit.genai.common.GenAiException;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24588a;
    public final /* synthetic */ f b;

    public /* synthetic */ d(f fVar, int i2) {
        this.f24588a = i2;
        this.b = fVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24588a;
        f fVar = this.b;
        switch (i2) {
            case 0:
                return l.v(new StringBuilder(), fVar.f24591c, " upgradeToVersion16() : ");
            case 1:
                return l.v(new StringBuilder(), fVar.f24591c, " upgradeToVersion8() : ");
            case 2:
                return l.v(new StringBuilder(), fVar.f24591c, " upgradeToVersion8() : ");
            case 3:
                return l.v(new StringBuilder(), fVar.f24591c, " upgradeToVersion14() : ");
            case 4:
                return l.v(new StringBuilder(), fVar.f24591c, " upgradeToVersion3() : ");
            case 5:
                return l.v(new StringBuilder(), fVar.f24591c, " upgradeToVersion3() : ");
            case 6:
                return l.v(new StringBuilder(), fVar.f24591c, " upgradeToVersion20() : ");
            case 7:
                return f.d(fVar);
            case 8:
                return l.v(new StringBuilder(), fVar.f24591c, " upgradeToVersion20() : ");
            case 9:
                return l.v(new StringBuilder(), fVar.f24591c, " upgradeToVersion23() : ");
            case 10:
                return l.v(new StringBuilder(), fVar.f24591c, " upgradeToVersion23() : Added version column to INAPP_STATS table");
            case 11:
                return f.e(fVar);
            case 12:
                return l.v(new StringBuilder(), fVar.f24591c, " onUpgrade() : Not a valid version to upgrade to");
            case 13:
                return l.v(new StringBuilder(), fVar.f24591c, " upgradeToVersion23() : ");
            case 14:
                return l.v(new StringBuilder(), fVar.f24591c, " upgradeToVersion22() : ");
            case 15:
                return f.q(fVar);
            case 16:
                return l.v(new StringBuilder(), fVar.f24591c, " upgradeToVersion22() : ");
            case 17:
                return l.v(new StringBuilder(), fVar.f24591c, " upgradeToVersion18() : ");
            case 18:
                return l.v(new StringBuilder(), fVar.f24591c, " upgradeToVersion18() : ");
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return l.v(new StringBuilder(), fVar.f24591c, " addCampaignIdToMessageTable() : ");
            case 20:
                return l.v(new StringBuilder(), fVar.f24591c, " upgradeToVersion24(): ");
            case 21:
                return l.v(new StringBuilder(), fVar.f24591c, " upgradeToVersion24(): Added attribute level column to ATTRIBUTE_CACHE table");
            case 22:
                return f.a(fVar);
            case 23:
                return l.v(new StringBuilder(), fVar.f24591c, " onUpgrade() : ");
            case 24:
                return l.v(new StringBuilder(), fVar.f24591c, " upgradeToVersion24() : ");
            case 25:
                return l.v(new StringBuilder(), fVar.f24591c, " upgradeToVersion6() : ");
            case 26:
                return l.v(new StringBuilder(), fVar.f24591c, " upgradeToVersion6() : ");
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return l.v(new StringBuilder(), fVar.f24591c, " upgradeToVersion25(): ");
            case 28:
                return f.k(fVar);
            default:
                return l.v(new StringBuilder(), fVar.f24591c, " upgradeToVersion25() : ");
        }
    }
}
