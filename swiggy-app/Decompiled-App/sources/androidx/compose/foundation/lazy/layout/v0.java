package androidx.compose.foundation.lazy.layout;

import android.animation.ValueAnimator;
import android.content.ContentValues;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.widget.ImageView;
import com.amazon.identity.auth.device.dataobject.AbstractDataObject;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import in.swiggy.android.dls.filterchip.inline.CompactInlineChip;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes3.dex */
public abstract class v0 implements com.airbnb.lottie.model.animatable.f, io.ktor.util.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4080a;
    public final Object b;

    public v0(int i2) {
        this.f4080a = i2;
        switch (i2) {
            case 2:
                int i3 = com.google.common.collect.k1.f23054a;
                this.b = new LinkedHashMap();
                break;
            case 3:
            case 5:
            case 7:
            default:
                androidx.collection.b0 b0Var = androidx.collection.q.f2187a;
                this.b = new androidx.collection.b0();
                break;
            case 4:
                this.b = new in.swiggy.android.commonsui.view.plainshimmer.b(0);
                break;
            case 6:
                this.b = new in.swiggy.android.dochatbot.shimmer.b();
                break;
            case 8:
                io.ktor.util.d dVar = new io.ktor.util.d();
                dVar.f86252a = io.ktor.util.d.f86249i;
                dVar.b = io.ktor.util.d.f86250j;
                dVar.f86254d = io.ktor.util.d.f86251k;
                this.b = dVar;
                break;
        }
    }

    public static String s(String[] strArr, String[] strArr2) {
        if (strArr == null && strArr2 == null) {
            return null;
        }
        if (strArr == null || strArr2 == null) {
            com.google.gson.internal.c.t("Both arguments have to be either null or not null!");
            return null;
        }
        if (strArr.length != strArr2.length) {
            com.google.gson.internal.c.t("selectionFields and selectionValues differ in length!");
            return null;
        }
        int i2 = 0;
        String strConcat = "";
        while (i2 < strArr.length) {
            StringBuilder sbY = androidx.camera.camera2.internal.l.y(strConcat);
            sbY.append(strArr[i2]);
            sbY.append(strArr2[i2] == null ? " IS NULL" : androidx.camera.camera2.internal.l.v(new StringBuilder(" = '"), strArr2[i2], "'"));
            strConcat = sbY.toString().concat(i2 != strArr.length + (-1) ? " AND " : "");
            i2++;
        }
        return strConcat;
    }

    public List A(String str) {
        str.getClass();
        return (List) ((Map) this.b).get(str);
    }

    public abstract u0 B(int i2, int i3, int i4, long j2);

    public List C(t0 t0Var, int i2, long j2) {
        androidx.collection.b0 b0Var = (androidx.collection.b0) this.b;
        List list = (List) b0Var.b(i2);
        if (list != null) {
            return list;
        }
        List listA = t0Var.a(i2);
        int size = listA.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.add(((androidx.compose.ui.layout.y0) listA.get(i3)).R(j2));
        }
        b0Var.i(i2, arrayList);
        return arrayList;
    }

    public abstract v0 D();

    public abstract v0 E();

    public abstract boolean F(boolean z);

    public abstract boolean G(boolean z);

    public void H(String str) {
        str.getClass();
    }

    public void I(String str) {
        str.getClass();
    }

    @Override // io.ktor.util.i
    public Set a() {
        Set setEntrySet = ((Map) this.b).entrySet();
        setEntrySet.getClass();
        Set setUnmodifiableSet = Collections.unmodifiableSet(setEntrySet);
        setUnmodifiableSet.getClass();
        return setUnmodifiableSet;
    }

    @Override // io.ktor.util.i
    public void b(String str, Iterable iterable) {
        str.getClass();
        iterable.getClass();
        List listY = y(str);
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            I((String) it.next());
        }
        kotlin.collections.f0.u(iterable, listY);
    }

    public int d(Cursor cursor, int i2) {
        if (i2 >= 0 && i2 < p().length) {
            return cursor.getColumnIndexOrThrow(p()[i2]);
        }
        com.google.gson.internal.c.t("colIndex is out of bound!");
        return 0;
    }

    @Override // com.airbnb.lottie.model.animatable.f
    public List e() {
        return (List) this.b;
    }

    public long f(AbstractDataObject abstractDataObject, Context context) {
        try {
            Objects.toString(abstractDataObject.e(context));
            SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) this.b;
            String strX = x();
            ContentValues contentValuesE = abstractDataObject.e(context);
            long jInsert = sQLiteDatabase == null ? sQLiteDatabase.insert(strX, null, contentValuesE) : SQLiteInstrumentation.insert(sQLiteDatabase, strX, null, contentValuesE);
            abstractDataObject.f14793a = jInsert;
            return jInsert;
        } catch (f.l unused) {
            return -1L;
        }
    }

    public AbstractDataObject g(long j2) {
        return o(new String[]{"rowid"}, new String[]{androidx.camera.camera2.internal.l.k(j2, "")});
    }

    public abstract AbstractDataObject h(Cursor cursor);

    /* JADX WARN: Code duplicated, block: B:25:0x0059 A[DONT_GENERATE, PHI: r2
  0x0059: PHI (r2v3 android.database.Cursor) = (r2v1 android.database.Cursor), (r2v4 android.database.Cursor) binds: [B:24:0x0057, B:21:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    public ArrayList i(String[] strArr, String[] strArr2) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                String strS = s(strArr, strArr2);
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) this.b;
                String strX = x();
                String[] strArrP = p();
                cursorQuery = sQLiteDatabase == null ? sQLiteDatabase.query(strX, strArrP, strS, null, null, null, null) : SQLiteInstrumentation.query(sQLiteDatabase, strX, strArrP, strS, null, null, null, null);
                if (cursorQuery != null) {
                    cursorQuery.moveToFirst();
                    while (!cursorQuery.isAfterLast()) {
                        AbstractDataObject abstractDataObjectH = h(cursorQuery);
                        if (abstractDataObjectH == null) {
                            throw new IllegalArgumentException("cursor contains invalid object!");
                        }
                        arrayList.add(abstractDataObjectH);
                        cursorQuery.moveToNext();
                    }
                }
            } catch (Exception e2) {
                e2.getMessage();
                arrayList.clear();
            }
            return arrayList;
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
    }

    @Override // com.airbnb.lottie.model.animatable.f
    public boolean isStatic() {
        List list = (List) this.b;
        return list.isEmpty() || (list.size() == 1 && ((com.airbnb.lottie.value.a) list.get(0)).c());
    }

    public void j() {
        try {
            String strS = s(null, null);
            SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) this.b;
            String strX = x();
            if (sQLiteDatabase == null) {
                sQLiteDatabase.delete(strX, strS, null);
            } else {
                SQLiteInstrumentation.delete(sQLiteDatabase, strX, strS, null);
            }
        } catch (Exception e2) {
            e2.getMessage();
        }
    }

    public void k(String str, String str2) {
        str.getClass();
        str2.getClass();
        I(str2);
        y(str).add(str2);
    }

    public abstract void l(CompactInlineChip compactInlineChip);

    public abstract void m(CompactInlineChip compactInlineChip);

    public abstract void n(DlsTextView dlsTextView, TextColor textColor, boolean z, long j2);

    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:31:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v2 */
    public AbstractDataObject o(String[] strArr, String[] strArr2) throws Throwable {
        Throwable th;
        Exception exc;
        Cursor cursorQuery;
        ?? r1 = 0;
        abstractDataObjectH = null;
        abstractDataObjectH = null;
        AbstractDataObject abstractDataObjectH = null;
        try {
            try {
                String strS = s(strArr, strArr2);
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) this.b;
                String strX = x();
                String[] strArrP = p();
                cursorQuery = sQLiteDatabase == null ? sQLiteDatabase.query(strX, strArrP, strS, null, null, null, null) : SQLiteInstrumentation.query(sQLiteDatabase, strX, strArrP, strS, null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        cursorQuery.moveToFirst();
                        abstractDataObjectH = h(cursorQuery);
                    } catch (Exception e2) {
                        exc = e2;
                        exc.getMessage();
                        if (cursorQuery != null) {
                        }
                        return abstractDataObjectH;
                    }
                }
                if (cursorQuery == null) {
                    return abstractDataObjectH;
                }
            } catch (Throwable th2) {
                th = th2;
                r1 = strArr;
                if (r1 != 0) {
                    throw th;
                }
                r1.close();
                throw th;
            }
        } catch (Exception e3) {
            exc = e3;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (r1 != 0) {
                throw th;
            }
            r1.close();
            throw th;
        }
        cursorQuery.close();
        return abstractDataObjectH;
    }

    public abstract String[] p();

    public in.swiggy.android.commonsui.view.plainshimmer.b q() {
        in.swiggy.android.commonsui.view.plainshimmer.b bVar = (in.swiggy.android.commonsui.view.plainshimmer.b) this.b;
        int i2 = bVar.f32895g;
        int[] iArr = bVar.b;
        if (i2 != 1) {
            int i3 = bVar.f32894f;
            iArr[0] = i3;
            int i4 = bVar.f32893e;
            iArr[1] = i4;
            iArr[2] = i4;
            iArr[3] = i3;
        } else {
            int i5 = bVar.f32893e;
            iArr[0] = i5;
            iArr[1] = i5;
            int i6 = bVar.f32894f;
            iArr[2] = i6;
            iArr[3] = i6;
        }
        float[] fArr = bVar.f32890a;
        if (i2 != 1) {
            fArr[0] = Math.max(((1.0f - bVar.f32900l) - bVar.f32901m) / 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            fArr[1] = Math.max(((1.0f - bVar.f32900l) - 0.001f) / 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            fArr[2] = Math.min(((bVar.f32900l + 1.0f) + 0.001f) / 2.0f, 1.0f);
            fArr[3] = Math.min(((bVar.f32900l + 1.0f) + bVar.f32901m) / 2.0f, 1.0f);
            return bVar;
        }
        fArr[0] = 0.0f;
        fArr[1] = Math.min(bVar.f32900l, 1.0f);
        fArr[2] = Math.min(bVar.f32900l + bVar.f32901m, 1.0f);
        fArr[3] = 1.0f;
        return bVar;
    }

    public in.swiggy.android.dochatbot.shimmer.b r() {
        in.swiggy.android.dochatbot.shimmer.b bVar = (in.swiggy.android.dochatbot.shimmer.b) this.b;
        int[] iArr = bVar.b;
        int i2 = bVar.f45545f;
        if (i2 == 0) {
            int i3 = bVar.f45544e;
            iArr[0] = i3;
            int i4 = bVar.f45543d;
            iArr[1] = i4;
            iArr[2] = i4;
            iArr[3] = i3;
        } else if (i2 == 1) {
            int i5 = bVar.f45543d;
            iArr[0] = i5;
            iArr[1] = i5;
            int i6 = bVar.f45544e;
            iArr[2] = i6;
            iArr[3] = i6;
        }
        float[] fArr = bVar.f45541a;
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (i2 != 0) {
            if (i2 != 1) {
                return bVar;
            }
            fArr[0] = 0.0f;
            float f3 = bVar.f45550k;
            fArr[1] = f3 > 1.0f ? 1.0f : f3;
            float f4 = f3 + bVar.f45551l;
            if (f4 > 1.0f) {
                f4 = 1.0f;
            }
            fArr[2] = f4;
            fArr[3] = 1.0f;
            return bVar;
        }
        float f5 = bVar.f45550k;
        float f6 = 1.0f - f5;
        float f7 = bVar.f45551l;
        float f8 = (f6 - f7) / 2.0f;
        if (f8 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            f8 = 0.0f;
        }
        fArr[0] = f8;
        float f9 = (f6 - 0.001f) / 2.0f;
        if (f9 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            f2 = f9;
        }
        fArr[1] = f2;
        float f10 = f5 + 1.0f;
        float f11 = (0.001f + f10) / 2.0f;
        if (f11 > 1.0f) {
            f11 = 1.0f;
        }
        fArr[2] = f11;
        float f12 = (f10 + f7) / 2.0f;
        fArr[3] = f12 <= 1.0f ? f12 : 1.0f;
        return bVar;
    }

    public abstract void t(ImageView imageView, boolean z);

    public String toString() {
        switch (this.f4080a) {
            case 1:
                StringBuilder sb = new StringBuilder();
                List list = (List) this.b;
                if (!list.isEmpty()) {
                    sb.append("values=");
                    sb.append(Arrays.toString(list.toArray()));
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public v0 u(TypedArray typedArray) {
        in.swiggy.android.commonsui.view.plainshimmer.b bVar = (in.swiggy.android.commonsui.view.plainshimmer.b) this.b;
        if (typedArray.hasValue(in.swiggy.android.commonsui.ui.p.PlainShimmerLayout_shimmer_clip_to_children)) {
            bVar.o = typedArray.getBoolean(in.swiggy.android.commonsui.ui.p.PlainShimmerLayout_shimmer_clip_to_children, bVar.o);
        }
        if (typedArray.hasValue(in.swiggy.android.commonsui.ui.p.PlainShimmerLayout_shimmer_auto_start)) {
            bVar.p = typedArray.getBoolean(in.swiggy.android.commonsui.ui.p.PlainShimmerLayout_shimmer_auto_start, bVar.p);
        }
        if (typedArray.hasValue(in.swiggy.android.commonsui.ui.p.PlainShimmerLayout_shimmer_base_alpha)) {
            bVar.f32894f = (((int) (Math.min(1.0f, Math.max(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, typedArray.getFloat(in.swiggy.android.commonsui.ui.p.PlainShimmerLayout_shimmer_base_alpha, 0.3f))) * 255.0f)) << 24) | (bVar.f32894f & 16777215);
        }
        if (typedArray.hasValue(in.swiggy.android.commonsui.ui.p.PlainShimmerLayout_shimmer_highlight_alpha)) {
            bVar.f32893e = (((int) (Math.min(1.0f, Math.max(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, typedArray.getFloat(in.swiggy.android.commonsui.ui.p.PlainShimmerLayout_shimmer_highlight_alpha, 1.0f))) * 255.0f)) << 24) | (16777215 & bVar.f32893e);
        }
        if (typedArray.hasValue(in.swiggy.android.commonsui.ui.p.PlainShimmerLayout_shimmer_duration)) {
            long j2 = typedArray.getInt(in.swiggy.android.commonsui.ui.p.PlainShimmerLayout_shimmer_duration, (int) bVar.t);
            if (j2 < 0) {
                com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.k(j2, "Given a negative duration: "));
                return null;
            }
            bVar.t = j2;
        }
        if (typedArray.hasValue(in.swiggy.android.commonsui.ui.p.PlainShimmerLayout_shimmer_repeat_count)) {
            bVar.r = typedArray.getInt(in.swiggy.android.commonsui.ui.p.PlainShimmerLayout_shimmer_repeat_count, bVar.r);
        }
        if (typedArray.hasValue(in.swiggy.android.commonsui.ui.p.PlainShimmerLayout_shimmer_repeat_delay)) {
            long j3 = typedArray.getInt(in.swiggy.android.commonsui.ui.p.PlainShimmerLayout_shimmer_repeat_delay, (int) bVar.u);
            if (j3 < 0) {
                com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.k(j3, "Given a negative repeat delay: "));
                return null;
            }
            bVar.u = j3;
        }
        if (typedArray.hasValue(in.swiggy.android.commonsui.ui.p.PlainShimmerLayout_shimmer_repeat_mode)) {
            bVar.s = typedArray.getInt(in.swiggy.android.commonsui.ui.p.PlainShimmerLayout_shimmer_repeat_mode, bVar.s);
        }
        if (typedArray.hasValue(in.swiggy.android.commonsui.ui.p.PlainShimmerLayout_shimmer_direction)) {
            int i2 = typedArray.getInt(in.swiggy.android.commonsui.ui.p.PlainShimmerLayout_shimmer_direction, bVar.f32892d);
            if (i2 == 1) {
                bVar.f32892d = 1;
            } else if (i2 == 2) {
                bVar.f32892d = 2;
            } else if (i2 != 3) {
                bVar.f32892d = 0;
            } else {
                bVar.f32892d = 3;
            }
        }
        if (typedArray.hasValue(in.swiggy.android.commonsui.ui.p.PlainShimmerLayout_shimmer_shape)) {
            if (typedArray.getInt(in.swiggy.android.commonsui.ui.p.PlainShimmerLayout_shimmer_shape, bVar.f32895g) != 1) {
                bVar.f32895g = 0;
            } else {
                bVar.f32895g = 1;
            }
        }
        if (typedArray.hasValue(in.swiggy.android.commonsui.ui.p.PlainShimmerLayout_shimmer_dropoff)) {
            float f2 = typedArray.getFloat(in.swiggy.android.commonsui.ui.p.PlainShimmerLayout_shimmer_dropoff, bVar.f32901m);
            if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                com.google.gson.internal.c.t(com.airbnb.lottie.compose.a.j(f2, "Given invalid dropoff value: "));
                return null;
            }
            bVar.f32901m = f2;
        }
        if (typedArray.hasValue(in.swiggy.android.commonsui.ui.p.PlainShimmerLayout_shimmer_fixed_width)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(in.swiggy.android.commonsui.ui.p.PlainShimmerLayout_shimmer_fixed_width, bVar.f32896h);
            if (dimensionPixelSize < 0) {
                com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.i(dimensionPixelSize, "Given invalid width: "));
                return null;
            }
            bVar.f32896h = dimensionPixelSize;
        }
        if (typedArray.hasValue(in.swiggy.android.commonsui.ui.p.PlainShimmerLayout_shimmer_fixed_height)) {
            int dimensionPixelSize2 = typedArray.getDimensionPixelSize(in.swiggy.android.commonsui.ui.p.PlainShimmerLayout_shimmer_fixed_height, bVar.f32897i);
            if (dimensionPixelSize2 < 0) {
                com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.i(dimensionPixelSize2, "Given invalid height: "));
                return null;
            }
            bVar.f32897i = dimensionPixelSize2;
        }
        if (typedArray.hasValue(in.swiggy.android.commonsui.ui.p.PlainShimmerLayout_shimmer_intensity)) {
            float f3 = typedArray.getFloat(in.swiggy.android.commonsui.ui.p.PlainShimmerLayout_shimmer_intensity, bVar.f32900l);
            if (f3 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                com.google.gson.internal.c.t(com.airbnb.lottie.compose.a.j(f3, "Given invalid intensity value: "));
                return null;
            }
            bVar.f32900l = f3;
        }
        if (typedArray.hasValue(in.swiggy.android.commonsui.ui.p.PlainShimmerLayout_shimmer_width_ratio)) {
            float f4 = typedArray.getFloat(in.swiggy.android.commonsui.ui.p.PlainShimmerLayout_shimmer_width_ratio, bVar.f32898j);
            if (f4 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                com.google.gson.internal.c.t(com.airbnb.lottie.compose.a.j(f4, "Given invalid width ratio: "));
                return null;
            }
            bVar.f32898j = f4;
        }
        if (typedArray.hasValue(in.swiggy.android.commonsui.ui.p.PlainShimmerLayout_shimmer_height_ratio)) {
            float f5 = typedArray.getFloat(in.swiggy.android.commonsui.ui.p.PlainShimmerLayout_shimmer_height_ratio, bVar.f32899k);
            if (f5 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                com.google.gson.internal.c.t(com.airbnb.lottie.compose.a.j(f5, "Given invalid height ratio: "));
                return null;
            }
            bVar.f32899k = f5;
        }
        if (typedArray.hasValue(in.swiggy.android.commonsui.ui.p.PlainShimmerLayout_shimmer_tilt)) {
            bVar.n = typedArray.getFloat(in.swiggy.android.commonsui.ui.p.PlainShimmerLayout_shimmer_tilt, bVar.n);
        }
        return D();
    }

    public v0 v(TypedArray typedArray) {
        in.swiggy.android.dochatbot.shimmer.b bVar = (in.swiggy.android.dochatbot.shimmer.b) this.b;
        if (typedArray.hasValue(in.swiggy.android.dochatbot.h.PlainShimmerLayout_shimmer_clip_to_children)) {
            bVar.o = typedArray.getBoolean(in.swiggy.android.dochatbot.h.PlainShimmerLayout_shimmer_clip_to_children, bVar.o);
        }
        if (typedArray.hasValue(in.swiggy.android.dochatbot.h.PlainShimmerLayout_shimmer_auto_start)) {
            bVar.p = typedArray.getBoolean(in.swiggy.android.dochatbot.h.PlainShimmerLayout_shimmer_auto_start, bVar.p);
        }
        if (typedArray.hasValue(in.swiggy.android.dochatbot.h.PlainShimmerLayout_shimmer_base_alpha)) {
            float f2 = typedArray.getFloat(in.swiggy.android.dochatbot.h.PlainShimmerLayout_shimmer_base_alpha, 0.3f);
            if (in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO >= f2) {
                f2 = 0.0f;
            }
            if (1.0f <= f2) {
                f2 = 1.0f;
            }
            bVar.f45544e = (((int) (f2 * 255.0f)) << 24) | (bVar.f45544e & 16777215);
        }
        if (typedArray.hasValue(in.swiggy.android.dochatbot.h.PlainShimmerLayout_shimmer_highlight_alpha)) {
            float f3 = typedArray.getFloat(in.swiggy.android.dochatbot.h.PlainShimmerLayout_shimmer_highlight_alpha, 1.0f);
            if (in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO >= f3) {
                f3 = 0.0f;
            }
            bVar.f45543d = (((int) ((1.0f > f3 ? f3 : 1.0f) * 255.0f)) << 24) | (16777215 & bVar.f45543d);
        }
        if (typedArray.hasValue(in.swiggy.android.dochatbot.h.PlainShimmerLayout_shimmer_duration)) {
            long j2 = typedArray.getInt(in.swiggy.android.dochatbot.h.PlainShimmerLayout_shimmer_duration, (int) bVar.t);
            if (j2 < 0) {
                com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.k(j2, "Given a negative duration: "));
                return null;
            }
            bVar.t = j2;
        }
        if (typedArray.hasValue(in.swiggy.android.dochatbot.h.PlainShimmerLayout_shimmer_repeat_count)) {
            bVar.r = typedArray.getInt(in.swiggy.android.dochatbot.h.PlainShimmerLayout_shimmer_repeat_count, bVar.r);
        }
        if (typedArray.hasValue(in.swiggy.android.dochatbot.h.PlainShimmerLayout_shimmer_repeat_delay)) {
            long j3 = typedArray.getInt(in.swiggy.android.dochatbot.h.PlainShimmerLayout_shimmer_repeat_delay, (int) bVar.u);
            if (j3 < 0) {
                com.google.gson.internal.c.t("Given a negative repeat delay");
                return null;
            }
            bVar.u = j3;
        }
        if (typedArray.hasValue(in.swiggy.android.dochatbot.h.PlainShimmerLayout_shimmer_repeat_mode)) {
            bVar.s = typedArray.getInt(in.swiggy.android.dochatbot.h.PlainShimmerLayout_shimmer_repeat_mode, bVar.s);
        }
        if (typedArray.hasValue(in.swiggy.android.dochatbot.h.PlainShimmerLayout_shimmer_direction)) {
            int i2 = typedArray.getInt(in.swiggy.android.dochatbot.h.PlainShimmerLayout_shimmer_direction, bVar.f45542c);
            if (i2 == 0) {
                bVar.f45542c = 0;
            } else if (i2 == 1) {
                bVar.f45542c = 1;
            } else if (i2 == 2) {
                bVar.f45542c = 2;
            } else if (i2 == 3) {
                bVar.f45542c = 3;
            }
        }
        if (typedArray.hasValue(in.swiggy.android.dochatbot.h.PlainShimmerLayout_shimmer_shape)) {
            int i3 = typedArray.getInt(in.swiggy.android.dochatbot.h.PlainShimmerLayout_shimmer_shape, bVar.f45545f);
            if (i3 == 0) {
                bVar.f45545f = 0;
            } else if (i3 == 1) {
                bVar.f45545f = 1;
            }
        }
        if (typedArray.hasValue(in.swiggy.android.dochatbot.h.PlainShimmerLayout_shimmer_dropoff)) {
            float f4 = typedArray.getFloat(in.swiggy.android.dochatbot.h.PlainShimmerLayout_shimmer_dropoff, bVar.f45551l);
            if (f4 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                com.google.gson.internal.c.t(com.airbnb.lottie.compose.a.j(f4, "Given invalid drop off value: "));
                return null;
            }
            bVar.f45551l = f4;
        }
        if (typedArray.hasValue(in.swiggy.android.dochatbot.h.PlainShimmerLayout_shimmer_fixed_width)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(in.swiggy.android.dochatbot.h.PlainShimmerLayout_shimmer_fixed_width, bVar.f45546g);
            if (dimensionPixelSize < 0) {
                com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.i(dimensionPixelSize, "Given invalid width: "));
                return null;
            }
            bVar.f45546g = dimensionPixelSize;
        }
        if (typedArray.hasValue(in.swiggy.android.dochatbot.h.PlainShimmerLayout_shimmer_fixed_height)) {
            int dimensionPixelSize2 = typedArray.getDimensionPixelSize(in.swiggy.android.dochatbot.h.PlainShimmerLayout_shimmer_fixed_height, bVar.f45547h);
            if (dimensionPixelSize2 < 0) {
                com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.i(dimensionPixelSize2, "Given invalid height: "));
                return null;
            }
            bVar.f45547h = dimensionPixelSize2;
        }
        if (typedArray.hasValue(in.swiggy.android.dochatbot.h.PlainShimmerLayout_shimmer_intensity)) {
            float f5 = typedArray.getFloat(in.swiggy.android.dochatbot.h.PlainShimmerLayout_shimmer_intensity, bVar.f45550k);
            if (f5 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                com.google.gson.internal.c.t(com.airbnb.lottie.compose.a.j(f5, "Given invalid intensity value: "));
                return null;
            }
            bVar.f45550k = f5;
        }
        if (typedArray.hasValue(in.swiggy.android.dochatbot.h.PlainShimmerLayout_shimmer_width_ratio)) {
            float f6 = typedArray.getFloat(in.swiggy.android.dochatbot.h.PlainShimmerLayout_shimmer_width_ratio, bVar.f45548i);
            if (f6 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                com.google.gson.internal.c.t(com.airbnb.lottie.compose.a.j(f6, "Given invalid width ratio: "));
                return null;
            }
            bVar.f45548i = f6;
        }
        if (typedArray.hasValue(in.swiggy.android.dochatbot.h.PlainShimmerLayout_shimmer_height_ratio)) {
            float f7 = typedArray.getFloat(in.swiggy.android.dochatbot.h.PlainShimmerLayout_shimmer_height_ratio, bVar.f45549j);
            if (f7 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                com.google.gson.internal.c.t(com.airbnb.lottie.compose.a.j(f7, "Given invalid height ratio: "));
                return null;
            }
            bVar.f45549j = f7;
        }
        if (typedArray.hasValue(in.swiggy.android.dochatbot.h.PlainShimmerLayout_shimmer_tilt)) {
            bVar.f45552m = typedArray.getFloat(in.swiggy.android.dochatbot.h.PlainShimmerLayout_shimmer_tilt, bVar.f45552m);
        }
        if (typedArray.hasValue(in.swiggy.android.dochatbot.h.PlainShimmerLayout_shimmer_colored)) {
            bVar.n = typedArray.getBoolean(in.swiggy.android.dochatbot.h.PlainShimmerLayout_shimmer_colored, bVar.n);
        }
        return E();
    }

    public abstract ValueAnimator w(int i2, int i3, long j2);

    public abstract String x();

    public List y(String str) {
        Map map = (Map) this.b;
        List list = (List) map.get(str);
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        H(str);
        map.put(str, arrayList);
        return arrayList;
    }

    public String z(String str) {
        List listA = A(str);
        if (listA != null) {
            return (String) CollectionsKt.firstOrNull(listA);
        }
        return null;
    }

    public v0(SQLiteDatabase sQLiteDatabase) {
        this.f4080a = 3;
        if (sQLiteDatabase != null) {
            this.b = sQLiteDatabase;
        } else {
            com.google.gson.internal.c.t("database can't be null!");
            throw null;
        }
    }

    public /* synthetic */ v0(Object obj, int i2) {
        this.f4080a = i2;
        this.b = obj;
    }
}
