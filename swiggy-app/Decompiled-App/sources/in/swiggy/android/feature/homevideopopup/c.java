package in.swiggy.android.feature.homevideopopup;

import android.content.SharedPreferences;
import com.facebook.appevents.internal.e;
import in.swiggy.android.commons.utils.w;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f49129a;
    public final in.swiggy.android.cappingsdk.b b;

    public c(SharedPreferences sharedPreferences, in.swiggy.android.cappingsdk.b bVar) {
        sharedPreferences.getClass();
        bVar.getClass();
        this.f49129a = sharedPreferences;
        this.b = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0062  */
    /* JADX WARN: Code duplicated, block: B:19:0x006b  */
    /* JADX WARN: Code duplicated, block: B:21:0x0071  */
    /* JADX WARN: Code duplicated, block: B:22:0x007a  */
    /* JADX WARN: Code duplicated, block: B:25:0x0083  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:32:0x00cc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:50:0x010a  */
    /* JADX WARN: Code duplicated, block: B:51:0x010c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00cd -> B:34:0x00d3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(int r19, java.util.List r20, kotlin.coroutines.jvm.internal.ContinuationImpl r21, boolean r22) {
        /*
            Method dump skipped, instruction units count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.feature.homevideopopup.c.a(int, java.util.List, kotlin.coroutines.jvm.internal.ContinuationImpl, boolean):java.lang.Object");
    }

    public final LinkedHashMap b() {
        Object objB;
        String string = this.f49129a.getString("video_popup_count", "");
        String str = string != null ? string : "";
        try {
            in.swiggy.android.commons.utils.gson.c cVarU = m.u();
            cVarU.getClass();
            objB = cVarU.b(str, new VideoDataManager$getSavedVideosCount$$inlined$toClass$1().getType());
        } catch (Throwable th) {
            w.l("Extension", th);
            objB = null;
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) objB;
        return linkedHashMap == null ? new LinkedHashMap() : linkedHashMap;
    }

    public final int c() {
        SharedPreferences sharedPreferences = this.f49129a;
        if (Intrinsics.e(sharedPreferences.getString("video_popup_last_day_key", ""), new SimpleDateFormat("dd-MM-yyyy").format(Calendar.getInstance().getTime()))) {
            return sharedPreferences.getInt("video_popup_count_today", 0);
        }
        return 0;
    }

    public final void d(String str, boolean z) {
        int i2;
        str.getClass();
        LinkedHashMap linkedHashMapB = b();
        SharedPreferences sharedPreferences = this.f49129a;
        if (z) {
            String string = sharedPreferences.getString("video_popup_last_day_key", "");
            String str2 = new SimpleDateFormat("dd-MM-yyyy").format(Calendar.getInstance().getTime());
            if (Intrinsics.e(string, str2)) {
                i2 = sharedPreferences.getInt("video_popup_count_today", 0);
            } else {
                e.P(sharedPreferences, "video_popup_last_day_key", str2);
                i2 = 0;
            }
            e.P(sharedPreferences, "video_popup_count_today", Integer.valueOf(i2 + 1));
        }
        if (linkedHashMapB.size() == 10) {
            linkedHashMapB.remove(((Map.Entry) linkedHashMapB.entrySet().iterator().next()).getKey());
        }
        Integer num = (Integer) linkedHashMapB.get(str);
        linkedHashMapB.put(str, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
        e.P(sharedPreferences, "video_popup_count", m.t().c(linkedHashMapB));
    }
}
