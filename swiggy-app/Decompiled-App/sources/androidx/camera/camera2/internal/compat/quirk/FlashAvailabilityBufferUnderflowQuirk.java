package androidx.camera.camera2.internal.compat.quirk;

import android.util.Pair;
import androidx.camera.core.impl.c1;
import java.util.HashSet;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class FlashAvailabilityBufferUnderflowQuirk implements c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashSet f1009a;

    static {
        HashSet hashSet = new HashSet();
        f1009a = hashSet;
        Locale locale = Locale.US;
        hashSet.add(new Pair("sprd".toLowerCase(locale), "lemp".toLowerCase(locale)));
        hashSet.add(new Pair("sprd".toLowerCase(locale), "DM20C".toLowerCase(locale)));
    }
}
