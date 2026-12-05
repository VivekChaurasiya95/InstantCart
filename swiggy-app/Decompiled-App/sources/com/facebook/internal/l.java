package com.facebook.internal;

import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import java.util.HashMap;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f16302a = new l();
    public static final HashMap b = new HashMap();

    public static final void a(g gVar, FeatureManager$Feature featureManager$Feature) {
        featureManager$Feature.getClass();
        n.c(new k(gVar, featureManager$Feature));
    }

    public static final boolean b(FeatureManager$Feature featureManager$Feature) {
        boolean z;
        featureManager$Feature.getClass();
        boolean z2 = false;
        if (FeatureManager$Feature.Unknown != featureManager$Feature) {
            if (FeatureManager$Feature.Core != featureManager$Feature) {
                String string = com.facebook.k.a().getSharedPreferences("com.facebook.internal.FEATURE_MANAGER", 0).getString(featureManager$Feature.toKey(), null);
                if (string == null || !string.equals("18.1.3")) {
                    FeatureManager$Feature parent = featureManager$Feature.getParent();
                    if (parent == featureManager$Feature) {
                        switch (j.f16300a[featureManager$Feature.ordinal()]) {
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 13:
                            case 14:
                            case 15:
                            case 16:
                            case 17:
                            case 18:
                            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                            case 36:
                                break;
                            default:
                                z2 = true;
                                break;
                        }
                        return n.b(featureManager$Feature.toKey(), com.facebook.k.b(), z2);
                    }
                    if (b(parent)) {
                        switch (j.f16300a[featureManager$Feature.ordinal()]) {
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 13:
                            case 14:
                            case 15:
                            case 16:
                            case 17:
                            case 18:
                            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                            case 36:
                                z = false;
                                break;
                            default:
                                z = true;
                                break;
                        }
                        if (n.b(featureManager$Feature.toKey(), com.facebook.k.b(), z)) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }
}
