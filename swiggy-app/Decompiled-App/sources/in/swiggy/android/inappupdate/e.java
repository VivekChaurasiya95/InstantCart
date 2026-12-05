package in.swiggy.android.inappupdate;

import android.content.SharedPreferences;
import androidx.work.impl.model.p;
import in.swiggy.android.commons.utils.t;
import in.swiggy.android.commons.utils.w;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.collections.EmptyList;
import kotlin.text.StringsKt;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.json.r;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f53401a;
    public final h b;

    public e(SharedPreferences sharedPreferences) {
        sharedPreferences.getClass();
        this.f53401a = sharedPreferences;
        this.b = new h(1, 1);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0076 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0078  */
    /* JADX WARN: Code duplicated, block: B:27:0x007a  */
    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0087  */
    /* JADX WARN: Code duplicated, block: B:33:0x008a  */
    /* JADX WARN: Code duplicated, block: B:42:0x00be  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:61:0x011d  */
    /* JADX WARN: Code duplicated, block: B:63:0x0120  */
    /* JADX WARN: Code duplicated, block: B:64:0x0122  */
    /* JADX WARN: Code duplicated, block: B:70:0x0093 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final boolean a(InAppUpdateType inAppUpdateType, String str) {
        String str2;
        Object objB;
        c cVar;
        h hVar;
        int i2;
        String str3;
        String str4;
        String string;
        List list;
        List list2;
        ArrayList arrayList;
        int i3;
        long jLongValue;
        int i4;
        int i5;
        inAppUpdateType.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        r rVar = t.f32023a;
        Object objB2 = null;
        if (!StringsKt.T(str)) {
            try {
                r rVar2 = t.f32023a;
                rVar2.getClass();
                str2 = str;
                try {
                    objB = rVar2.b(str2, c.Companion.serializer());
                } catch (Throwable th) {
                    th = th;
                    w.l(t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while decoding : ", th.getMessage())));
                    objB = null;
                }
            } catch (Throwable th2) {
                th = th2;
                str2 = str;
            }
            cVar = (c) objB;
            hVar = this.b;
            if (cVar != null && (i4 = cVar.f53399a) > 0 && (i5 = cVar.b) > 0) {
                hVar = new h(i4, i5);
            }
            long millis = TimeUnit.DAYS.toMillis(hVar.b);
            i2 = d.f53400a[inAppUpdateType.ordinal()];
            str3 = "inappupdate_optional_timestamps";
            if (i2 != 1) {
                str4 = "inappupdate_optional_timestamps";
            } else {
                if (i2 == 2) {
                    p.j();
                    return false;
                }
                str4 = "inappupdate_force_timestamps";
            }
            SharedPreferences sharedPreferences = this.f53401a;
            string = sharedPreferences.getString(str4, null);
            if (string == null) {
                list2 = EmptyList.f87280a;
            } else {
                r rVar3 = t.f32023a;
                if (!StringsKt.T(string)) {
                    try {
                        r rVar4 = t.f32023a;
                        rVar4.getClass();
                        objB2 = rVar4.b(string, new kotlinx.serialization.internal.e(v0.f88578a, 0));
                    } catch (Throwable th3) {
                        w.l(t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while decoding : ", th3.getMessage())));
                        objB2 = null;
                    }
                }
                list = (List) objB2;
                if (list == null) {
                    list2 = EmptyList.f87280a;
                } else {
                    list2 = list;
                }
            }
            arrayList = new ArrayList();
            for (Object obj : list2) {
                jLongValue = ((Number) obj).longValue();
                if (jLongValue > jCurrentTimeMillis && jCurrentTimeMillis - jLongValue < millis) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            int i6 = hVar.f53403a;
            if ((inAppUpdateType != InAppUpdateType.FORCE && StringsKt.T(str2)) || size < i6) {
                ArrayList arrayList2 = new ArrayList(arrayList);
                arrayList2.add(Long.valueOf(jCurrentTimeMillis));
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                i3 = d.f53400a[inAppUpdateType.ordinal()];
                if (i3 != 1) {
                    if (i3 == 2) {
                        p.j();
                        return false;
                    }
                    str3 = "inappupdate_force_timestamps";
                }
                r rVar5 = t.f32023a;
                rVar5.getClass();
                editorEdit.putString(str3, rVar5.d(new kotlinx.serialization.internal.e(v0.f88578a, 0), arrayList2)).apply();
                return true;
            }
        }
        str2 = str;
        objB = null;
        cVar = (c) objB;
        hVar = this.b;
        if (cVar != null) {
            hVar = new h(i4, i5);
        }
        long millis2 = TimeUnit.DAYS.toMillis(hVar.b);
        i2 = d.f53400a[inAppUpdateType.ordinal()];
        str3 = "inappupdate_optional_timestamps";
        if (i2 != 1) {
            str4 = "inappupdate_optional_timestamps";
        } else {
            if (i2 == 2) {
                p.j();
                return false;
            }
            str4 = "inappupdate_force_timestamps";
        }
        SharedPreferences sharedPreferences2 = this.f53401a;
        string = sharedPreferences2.getString(str4, null);
        if (string == null) {
            list2 = EmptyList.f87280a;
        } else {
            r rVar6 = t.f32023a;
            if (!StringsKt.T(string)) {
                r rVar7 = t.f32023a;
                rVar7.getClass();
                objB2 = rVar7.b(string, new kotlinx.serialization.internal.e(v0.f88578a, 0));
            }
            list = (List) objB2;
            if (list == null) {
                list2 = EmptyList.f87280a;
            } else {
                list2 = list;
            }
        }
        arrayList = new ArrayList();
        while (r0.hasNext()) {
            jLongValue = ((Number) obj).longValue();
            if (jLongValue > jCurrentTimeMillis) {
            }
        }
        int size2 = arrayList.size();
        int i7 = hVar.f53403a;
        return inAppUpdateType != InAppUpdateType.FORCE ? false : false;
        ArrayList arrayList3 = new ArrayList(arrayList);
        arrayList3.add(Long.valueOf(jCurrentTimeMillis));
        SharedPreferences.Editor editorEdit2 = sharedPreferences2.edit();
        i3 = d.f53400a[inAppUpdateType.ordinal()];
        if (i3 != 1) {
            if (i3 == 2) {
                p.j();
                return false;
            }
            str3 = "inappupdate_force_timestamps";
        }
        r rVar8 = t.f32023a;
        rVar8.getClass();
        editorEdit2.putString(str3, rVar8.d(new kotlinx.serialization.internal.e(v0.f88578a, 0), arrayList3)).apply();
        return true;
    }
}
