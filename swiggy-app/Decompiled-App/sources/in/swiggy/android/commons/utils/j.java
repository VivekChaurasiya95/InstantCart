package in.swiggy.android.commons.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.Build;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.r0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f32002a;
    public final Lazy b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f32003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.collection.g f32004d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Integer f32005e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f32006f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f32007g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f32008h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f32009i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Integer f32010j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Integer f32011k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f32012l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f32013m;
    public final Lazy n;
    public boolean o;
    public boolean p;
    public boolean q;

    public j(Context context, SharedPreferences sharedPreferences) {
        context.getClass();
        sharedPreferences.getClass();
        this.f32002a = sharedPreferences;
        this.b = LazyKt.lazy(new in.swiggy.android.cappingsdk.periodic.module.b(25));
        this.f32003c = LazyKt.lazy(new in.swiggy.android.cappingsdk.periodic.module.b(26));
        this.f32006f = LazyKt.lazy(new com.moengage.core.internal.data.reports.l(this, 20));
        this.f32007g = LazyKt.lazy(new androidx.compose.animation.core.d(14, context, this));
        this.f32008h = context.getResources().getDisplayMetrics().widthPixels;
        this.f32009i = context.getResources().getDisplayMetrics().heightPixels;
        this.f32012l = LazyKt.lazy(new com.moengage.core.internal.lifecycle.k(context, 1));
        this.f32013m = LazyKt.lazy(new in.swiggy.android.cappingsdk.periodic.module.b(27));
        this.n = LazyKt.lazy(new in.swiggy.android.cappingsdk.periodic.module.b(28));
        this.q = true;
    }

    public final androidx.collection.g a() {
        this.o = true;
        androidx.collection.g gVar = new androidx.collection.g(0);
        androidx.collection.g gVar2 = this.f32004d;
        if (gVar2 != null) {
            for (Map.Entry entry : (androidx.collection.a) gVar2.entrySet()) {
                Object value = entry.getValue();
                value.getClass();
                List listS0 = CollectionsKt.s0(new h(0), r0.u((Map) value));
                if (listS0.size() > 5) {
                    listS0 = listS0.subList(0, 5);
                }
                gVar.put(String.valueOf(entry.getKey()), listS0.toString());
            }
        }
        return gVar;
    }

    public final String b() {
        this.o = true;
        return this.f32010j + "," + this.f32011k + "," + this.f32005e;
    }

    public final int c() {
        int iIntValue;
        Integer num;
        int dimensionPixelSize;
        int i2 = Resources.getSystem().getDisplayMetrics().densityDpi;
        if (f()) {
            if (this.f32011k == null) {
                this.f32011k = Integer.valueOf(Resources.getSystem().getDisplayMetrics().heightPixels);
            }
            Integer num2 = this.f32011k;
            num2.getClass();
            iIntValue = num2.intValue();
        } else if (!((Boolean) this.f32006f.getF87262a()).booleanValue()) {
            iIntValue = this.f32009i;
        } else if (((Boolean) this.f32012l.getF87262a()).booleanValue()) {
            iIntValue = ((Number) this.n.getF87262a()).intValue();
        } else {
            Integer num3 = this.f32005e;
            iIntValue = (num3 == null || num3.intValue() != i2 || (num = this.f32011k) == null) ? ((Number) e().b).intValue() : num.intValue();
        }
        if (Build.VERSION.SDK_INT < 35) {
            return iIntValue;
        }
        int dimensionPixelSize2 = 0;
        try {
            int identifier = Resources.getSystem().getIdentifier("status_bar_height", "dimen", "android");
            dimensionPixelSize = identifier > 0 ? Resources.getSystem().getDimensionPixelSize(identifier) : 0;
        } catch (Exception unused) {
        }
        try {
            int identifier2 = Resources.getSystem().getIdentifier("navigation_bar_height", "dimen", "android");
            if (identifier2 > 0) {
                dimensionPixelSize2 = Resources.getSystem().getDimensionPixelSize(identifier2);
            }
        } catch (Exception unused2) {
        }
        return (iIntValue - dimensionPixelSize) - dimensionPixelSize2;
    }

    public final int d() {
        int iIntValue;
        Integer num;
        String name;
        int i2 = Resources.getSystem().getDisplayMetrics().densityDpi;
        if (f()) {
            if (this.f32010j == null) {
                this.f32010j = Integer.valueOf(Resources.getSystem().getDisplayMetrics().widthPixels);
            }
            Integer num2 = this.f32010j;
            num2.getClass();
            iIntValue = num2.intValue();
        } else if (!((Boolean) this.f32006f.getF87262a()).booleanValue()) {
            iIntValue = this.f32008h;
        } else if (((Boolean) this.f32012l.getF87262a()).booleanValue()) {
            iIntValue = ((Number) this.f32013m.getF87262a()).intValue();
        } else {
            Integer num3 = this.f32005e;
            iIntValue = (num3 == null || num3.intValue() != i2 || (num = this.f32010j) == null) ? ((Number) e().f87263a).intValue() : num.intValue();
        }
        int iC = c();
        if (iIntValue > iC && !this.p) {
            this.p = true;
            if (j.class.isAnonymousClass()) {
                name = j.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = j.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            androidx.collection.g gVar = this.f32004d;
            StringBuilder sbU = defpackage.w.u("width > height ", " ", iIntValue, iC, ", dimensionHashMap: ");
            sbU.append(gVar);
            w.l(name, new Exception(sbU.toString()));
        }
        return iIntValue;
    }

    /* JADX WARN: Code duplicated, block: B:79:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:82:0x01f9 A[Catch: Exception -> 0x022f, TryCatch #1 {Exception -> 0x022f, blocks: (B:78:0x01cf, B:80:0x01e5, B:82:0x01f9, B:90:0x0222, B:85:0x0204, B:86:0x020a, B:89:0x0215), top: B:216:0x01cf }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0203  */
    /* JADX WARN: Code duplicated, block: B:85:0x0204 A[Catch: Exception -> 0x022f, TryCatch #1 {Exception -> 0x022f, blocks: (B:78:0x01cf, B:80:0x01e5, B:82:0x01f9, B:90:0x0222, B:85:0x0204, B:86:0x020a, B:89:0x0215), top: B:216:0x01cf }] */
    /* JADX WARN: Code duplicated, block: B:86:0x020a A[Catch: Exception -> 0x022f, TryCatch #1 {Exception -> 0x022f, blocks: (B:78:0x01cf, B:80:0x01e5, B:82:0x01f9, B:90:0x0222, B:85:0x0204, B:86:0x020a, B:89:0x0215), top: B:216:0x01cf }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0214  */
    /* JADX WARN: Code duplicated, block: B:89:0x0215 A[Catch: Exception -> 0x022f, TryCatch #1 {Exception -> 0x022f, blocks: (B:78:0x01cf, B:80:0x01e5, B:82:0x01f9, B:90:0x0222, B:85:0x0204, B:86:0x020a, B:89:0x0215), top: B:216:0x01cf }] */
    public final Pair e() {
        String name;
        int i2;
        String name2;
        androidx.collection.g gVar;
        String name3;
        Pair pair;
        String name4;
        String name5;
        int i3;
        String name6;
        String name7;
        androidx.collection.g gVar2;
        androidx.collection.g gVar3;
        androidx.collection.g gVar4;
        List listU;
        androidx.collection.g gVar5;
        androidx.collection.g gVar6;
        androidx.collection.g gVar7;
        Integer num;
        String name8;
        String name9;
        String name10;
        androidx.collection.g gVar8 = this.f32004d;
        SharedPreferences sharedPreferences = this.f32002a;
        if (gVar8 == null) {
            String string = sharedPreferences.getString("android_device_dimension_map_v1", null);
            try {
                if (j.class.isAnonymousClass()) {
                    name9 = j.class.getName();
                    if (name9.length() > 23) {
                        name9 = name9.substring(name9.length() - 23, name9.length());
                    }
                } else {
                    name9 = j.class.getSimpleName();
                    if (name9.length() > 23) {
                        name9 = name9.substring(0, 23);
                    }
                }
                w.e(name9.concat("-before"), String.valueOf(string));
                Gson gson = (Gson) this.b.getF87262a();
                Object objFromJson = gson == null ? gson.fromJson(string, androidx.collection.g.class) : GsonInstrumentation.fromJson(gson, string, androidx.collection.g.class);
                androidx.collection.g gVar9 = objFromJson instanceof androidx.collection.g ? (androidx.collection.g) objFromJson : null;
                if (gVar9 == null) {
                    gVar9 = new androidx.collection.g(0);
                }
                this.f32004d = gVar9;
                if (j.class.isAnonymousClass()) {
                    name10 = j.class.getName();
                    if (name10.length() > 23) {
                        name10 = name10.substring(name10.length() - 23, name10.length());
                    }
                } else {
                    name10 = j.class.getSimpleName();
                    if (name10.length() > 23) {
                        name10 = name10.substring(0, 23);
                    }
                }
                w.e(name10.concat("-after"), String.valueOf(this.f32004d));
            } catch (Exception e2) {
                this.f32004d = new androidx.collection.g(0);
                if (j.class.isAnonymousClass()) {
                    name8 = j.class.getName();
                    if (name8.length() > 23) {
                        name8 = name8.substring(name8.length() - 23, name8.length());
                    }
                } else {
                    name8 = j.class.getSimpleName();
                    if (name8.length() > 23) {
                        name8 = name8.substring(0, 23);
                    }
                }
                w.l(name8, e2);
            }
        }
        int i4 = Resources.getSystem().getDisplayMetrics().widthPixels;
        int i5 = Resources.getSystem().getDisplayMetrics().heightPixels;
        int i6 = Resources.getSystem().getDisplayMetrics().densityDpi;
        this.f32005e = Integer.valueOf(i6);
        if (j.class.isAnonymousClass()) {
            name = j.class.getName();
            if (name.length() > 23) {
                name = name.substring(name.length() - 23, name.length());
            }
        } else {
            name = j.class.getSimpleName();
            if (name.length() > 23) {
                name = name.substring(0, 23);
            }
        }
        w.e(name.concat("-new-values"), i4 + "-" + i5 + "-" + i6);
        androidx.collection.g gVar10 = this.f32004d;
        Lazy lazy = this.f32003c;
        if (gVar10 == null || gVar10.isEmpty()) {
            try {
                androidx.collection.g gVarG = g(sharedPreferences.getString("android_device_dimension_map", null));
                String str = i4 + "," + i5;
                Integer num2 = (Integer) gVarG.get(str);
                if (num2 != null) {
                    int iIntValue = num2.intValue();
                    Pair pair2 = (Pair) CollectionsKt.firstOrNull(CollectionsKt.s0(new h(1), r0.u(gVarG)));
                    if (pair2 == null || !Intrinsics.e(pair2.f87263a, str) || (gVar = this.f32004d) == null) {
                        i2 = 1;
                    } else {
                        i2 = 1;
                        try {
                        } catch (Exception unused) {
                        }
                    }
                    kotlinx.coroutines.n.w((kotlinx.coroutines.d0) lazy.getF87262a(), null, null, new DisplayMetrics$clearOldDimensionMap$1(this, null), 3);
                    if (j.class.isAnonymousClass()) {
                        name2 = j.class.getName();
                        if (name2.length() <= 23) {
                            name2 = name2.substring(name2.length() - 23, name2.length());
                        }
                    } else {
                        name2 = j.class.getSimpleName();
                        if (name2.length() <= 23) {
                            name2 = name2.substring(0, 23);
                        }
                    }
                    w.e(name2.concat("-after"), String.valueOf(this.f32004d));
                } else {
                    i2 = 1;
                    kotlinx.coroutines.n.w((kotlinx.coroutines.d0) lazy.getF87262a(), null, null, new DisplayMetrics$clearOldDimensionMap$1(this, null), 3);
                    if (j.class.isAnonymousClass()) {
                        name2 = j.class.getSimpleName();
                        if (name2.length() <= 23) {
                            name2 = name2.substring(0, 23);
                        }
                    } else {
                        name2 = j.class.getName();
                        if (name2.length() <= 23) {
                            name2 = name2.substring(name2.length() - 23, name2.length());
                        }
                    }
                    w.e(name2.concat("-after"), String.valueOf(this.f32004d));
                }
            } catch (Exception unused2) {
                i2 = 1;
            }
        } else {
            i2 = 1;
        }
        String str2 = i4 + "," + i5;
        androidx.collection.g gVar11 = this.f32004d;
        int iIntValue2 = (gVar11 == null || (gVar7 = (androidx.collection.g) gVar11.get(Integer.valueOf(i6))) == null || (num = (Integer) gVar7.get(str2)) == null) ? 0 : num.intValue();
        if (i4 < i5) {
            androidx.collection.g gVar12 = this.f32004d;
            if ((gVar12 != null ? (androidx.collection.g) gVar12.get(Integer.valueOf(i6)) : null) == null && (gVar6 = this.f32004d) != null) {
            }
            androidx.collection.g gVar13 = this.f32004d;
            if (gVar13 != null && (gVar5 = (androidx.collection.g) gVar13.get(Integer.valueOf(i6))) != null) {
            }
        }
        androidx.collection.g gVar14 = this.f32004d;
        List<Pair> listS0 = (gVar14 == null || (gVar4 = (androidx.collection.g) gVar14.get(Integer.valueOf(i6))) == null || (listU = r0.u(gVar4)) == null) ? null : CollectionsKt.s0(new i(), listU);
        int size = listS0 != null ? listS0.size() : 0;
        if (size > 20) {
            if (j.class.isAnonymousClass()) {
                name5 = j.class.getName();
                if (name5.length() > 23) {
                    name5 = name5.substring(name5.length() - 23, name5.length());
                }
            } else {
                name5 = j.class.getSimpleName();
                if (name5.length() > 23) {
                    name5 = name5.substring(0, 23);
                }
            }
            w.e(name5.concat("-resize"), "hashmap-overloaded-" + listS0);
            if (listS0 != null) {
                i3 = 0;
                listS0 = listS0.subList(0, Integer.min(size, 10));
            } else {
                i3 = 0;
                listS0 = null;
            }
            if (j.class.isAnonymousClass()) {
                name6 = j.class.getName();
                if (name6.length() > 23) {
                    name6 = name6.substring(name6.length() - 23, name6.length());
                }
            } else {
                name6 = j.class.getSimpleName();
                if (name6.length() > 23) {
                    name6 = name6.substring(i3, 23);
                }
            }
            w.e(name6.concat("-resize-list"), "hashmap-overloaded-" + listS0);
            androidx.collection.g gVar15 = this.f32004d;
            if (gVar15 != null && (gVar3 = (androidx.collection.g) gVar15.get(Integer.valueOf(i6))) != null) {
                gVar3.clear();
            }
            if (listS0 != null) {
                for (Pair pair3 : listS0) {
                    androidx.collection.g gVar16 = this.f32004d;
                    if (gVar16 != null && (gVar2 = (androidx.collection.g) gVar16.get(Integer.valueOf(i6))) != null) {
                    }
                }
            }
            if (j.class.isAnonymousClass()) {
                name7 = j.class.getName();
                if (name7.length() > 23) {
                    name7 = name7.substring(name7.length() - 23, name7.length());
                }
            } else {
                name7 = j.class.getSimpleName();
                if (name7.length() > 23) {
                    name7 = name7.substring(0, 23);
                }
            }
            w.e(name7.concat("-resize"), "new-hashmap-" + this.f32004d);
        }
        if (j.class.isAnonymousClass()) {
            name3 = j.class.getName();
            if (name3.length() > 23) {
                name3 = name3.substring(name3.length() - 23, name3.length());
            }
        } else {
            name3 = j.class.getSimpleName();
            if (name3.length() > 23) {
                name3 = name3.substring(0, 23);
            }
        }
        w.e(name3.concat("-finalList"), "new-hashmap-" + this.f32004d + " -- " + (listS0 != null ? (Pair) listS0.get(0) : null));
        if (listS0 == null || (pair = (Pair) CollectionsKt.firstOrNull(listS0)) == null) {
            return new Pair(Integer.valueOf(Integer.min(i4, i5)), Integer.valueOf(Integer.max(i4, i5)));
        }
        try {
            androidx.collection.g gVar17 = this.f32004d;
            if (gVar17 != null) {
                kotlinx.coroutines.n.w((kotlinx.coroutines.d0) lazy.getF87262a(), null, null, new DisplayMetrics$saveDimensionHashMap$1$1(gVar17, this, null), 3);
            }
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) pair.f87263a, new String[]{","}, false, 0, 6, null);
            Integer numValueOf = Integer.valueOf(Integer.parseInt((String) listSplit$default.get(0)));
            Integer numValueOf2 = Integer.valueOf(Integer.parseInt((String) listSplit$default.get(i2)));
            Pair pair4 = new Pair(numValueOf, numValueOf2);
            this.f32010j = numValueOf;
            this.f32011k = numValueOf2;
            return pair4;
        } catch (Exception e3) {
            if (j.class.isAnonymousClass()) {
                name4 = j.class.getName();
                if (name4.length() > 23) {
                    name4 = name4.substring(name4.length() - 23, name4.length());
                }
            } else {
                name4 = j.class.getSimpleName();
                if (name4.length() > 23) {
                    name4 = name4.substring(0, 23);
                }
            }
            w.l(name4, e3);
            return new Pair(Integer.valueOf(Integer.min(i4, i5)), Integer.valueOf(Integer.max(i4, i5)));
        }
    }

    public final boolean f() {
        return ((Boolean) this.f32007g.getF87262a()).booleanValue();
    }

    public final androidx.collection.g g(String str) {
        Object failure;
        JsonPrimitive asJsonPrimitive;
        Number asNumber;
        Gson gson = (Gson) this.b.getF87262a();
        JsonObject jsonObject = (JsonObject) (gson == null ? gson.fromJson(str, JsonObject.class) : GsonInstrumentation.fromJson(gson, str, JsonObject.class));
        if (jsonObject == null) {
            return new androidx.collection.g(0);
        }
        androidx.collection.g gVar = new androidx.collection.g(0);
        Set<Map.Entry<String, JsonElement>> setEntrySet = jsonObject.entrySet();
        setEntrySet.getClass();
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            try {
                kotlin.k kVar = Result.b;
                Object value = entry.getValue();
                if (!((JsonElement) value).isJsonPrimitive()) {
                    value = null;
                }
                JsonElement jsonElement = (JsonElement) value;
                failure = (jsonElement == null || (asJsonPrimitive = jsonElement.getAsJsonPrimitive()) == null || (asNumber = asJsonPrimitive.getAsNumber()) == null) ? null : Integer.valueOf(asNumber.intValue());
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            Integer num = (Integer) (failure instanceof Result.Failure ? null : failure);
            if (num != null) {
                gVar.put(entry.getKey(), Integer.valueOf(num.intValue()));
            }
        }
        return gVar;
    }

    public final void h(int i2, int i3) {
        if (i2 > 0) {
            this.f32010j = Integer.valueOf(i2);
        }
        if (i3 > 0) {
            this.f32011k = Integer.valueOf(i3);
        }
    }
}
