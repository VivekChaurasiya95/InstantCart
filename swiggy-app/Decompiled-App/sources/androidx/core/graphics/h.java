package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.text.PositionedGlyphs;
import android.graphics.text.TextRunShaper;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import androidx.collection.w;
import androidx.compose.foundation.p2;
import in.swiggy.android.dish.dishviewmodels.h0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.facebook.appevents.c f9777a;
    public static final w b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Paint f9778c;

    static {
        Trace.beginSection(com.bumptech.glide.d.E0("TypefaceCompat static init"));
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            f9777a = new n();
        } else if (i2 >= 29) {
            f9777a = new m();
        } else if (i2 >= 28) {
            f9777a = new l();
        } else if (i2 >= 26) {
            f9777a = new k();
        } else if (j.M0()) {
            f9777a = new j();
        } else {
            f9777a = new i();
        }
        b = new w(16);
        f9778c = null;
        Trace.endSection();
    }

    public static Typeface a(Context context, androidx.core.provider.h[] hVarArr, int i2) {
        Trace.beginSection(com.bumptech.glide.d.E0("TypefaceCompat.createFromFontInfo"));
        try {
            return f9777a.l(context, hVarArr, i2);
        } finally {
            Trace.endSection();
        }
    }

    public static Typeface b(Context context, androidx.core.content.res.d dVar, Resources resources, int i2, String str, int i3, int i4, in.swiggy.android.feature.logout.a aVar, boolean z) {
        Typeface typefaceK;
        Typeface typefaceBuild;
        FontFamily fontFamilyBuild;
        boolean z2 = dVar instanceof androidx.core.content.res.g;
        int i5 = 2;
        w wVar = b;
        if (z2) {
            androidx.core.content.res.g gVar = (androidx.core.content.res.g) dVar;
            String strC = gVar.c();
            if (TextUtils.isEmpty(strC) || (typefaceBuild = d(strC)) == null) {
                ArrayList arrayList = (ArrayList) gVar.b();
                if (arrayList.size() != 1) {
                    if (Build.VERSION.SDK_INT >= 31) {
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList.size()) {
                                Typeface.CustomFallbackBuilder customFallbackBuilderB = null;
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList.size()) {
                                        androidx.core.provider.d dVar2 = (androidx.core.provider.d) arrayList.get(i7);
                                        if (i7 == arrayList.size() - 1 && TextUtils.isEmpty(dVar2.f9818g)) {
                                            customFallbackBuilderB.setSystemFallback(dVar2.f9817f);
                                        } else {
                                            String str2 = dVar2.f9817f;
                                            String str3 = dVar2.f9818g;
                                            Font fontE = e(d(str2));
                                            if (fontE == null) {
                                                Log.w("TypefaceCompat", "Unable identify the primary font for " + dVar2.f9817f + ". Falling back to provider font.");
                                            } else {
                                                if (TextUtils.isEmpty(str3)) {
                                                    try {
                                                        g.c();
                                                        p2.e();
                                                        fontFamilyBuild = p2.c(f.a(fontE).setFontVariationSettings(str3).build()).build();
                                                    } catch (IOException unused) {
                                                        Log.e("TypefaceCompat", "Failed to clone Font instance. Fall back to provider font.");
                                                    }
                                                } else {
                                                    fontFamilyBuild = g.a(fontE).build();
                                                }
                                                if (customFallbackBuilderB == null) {
                                                    customFallbackBuilderB = p2.b(fontFamilyBuild);
                                                } else {
                                                    customFallbackBuilderB.addCustomFallback(fontFamilyBuild);
                                                }
                                                i7++;
                                            }
                                        }
                                    }
                                    typefaceBuild = customFallbackBuilderB.build();
                                    break;
                                }
                            }
                            if (d(((androidx.core.provider.d) arrayList.get(i6)).f9817f) != null) {
                                i6++;
                            }
                            typefaceBuild = null;
                            break;
                        }
                    }
                    typefaceBuild = null;
                    break;
                }
                typefaceBuild = d(((androidx.core.provider.d) arrayList.get(0)).f9817f);
            }
            if (typefaceBuild != null) {
                if (aVar != null) {
                    new Handler(Looper.getMainLooper()).post(new androidx.activity.d(i5, aVar, typefaceBuild));
                }
                wVar.put(c(resources, i2, str, i3, i4), typefaceBuild);
                return typefaceBuild;
            }
            boolean z3 = !z ? aVar != null : gVar.a() != 0;
            int iD = z ? gVar.d() : -1;
            Handler handler = new Handler(Looper.getMainLooper());
            i.c cVar = new i.c(aVar, 15);
            List listB = gVar.b();
            in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar2 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a(cVar, h0.o(handler));
            if (z3) {
                ArrayList arrayList2 = (ArrayList) listB;
                if (arrayList2.size() > 1) {
                    com.google.gson.internal.c.t("Fallbacks with blocking fetches are not supported for performance reasons");
                    return null;
                }
                typefaceK = androidx.core.provider.g.d(context, (androidx.core.provider.d) arrayList2.get(0), aVar2, i4, iD);
            } else {
                typefaceK = androidx.core.provider.g.c(context, listB, i4, aVar2);
            }
        } else {
            typefaceK = f9777a.k(context, (androidx.core.content.res.e) dVar, resources, i4);
            if (aVar != null) {
                if (typefaceK != null) {
                    new Handler(Looper.getMainLooper()).post(new androidx.activity.d(i5, aVar, typefaceK));
                } else {
                    aVar.h(-3);
                }
            }
        }
        if (typefaceK != null) {
            wVar.put(c(resources, i2, str, i3, i4), typefaceK);
        }
        return typefaceK;
    }

    public static String c(Resources resources, int i2, String str, int i3, int i4) {
        return resources.getResourcePackageName(i2) + '-' + str + '-' + i3 + '-' + i2 + '-' + i4;
    }

    public static Typeface d(String str) {
        if (str != null && !str.isEmpty()) {
            Typeface typefaceCreate = Typeface.create(str, 0);
            Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
            if (typefaceCreate != null && !typefaceCreate.equals(typefaceCreate2)) {
                return typefaceCreate;
            }
        }
        return null;
    }

    public static Font e(Typeface typeface) {
        if (f9778c == null) {
            f9778c = new Paint();
        }
        f9778c.setTextSize(10.0f);
        f9778c.setTypeface(typeface);
        PositionedGlyphs positionedGlyphsShapeTextRun = TextRunShaper.shapeTextRun((CharSequence) " ", 0, 1, 0, 1, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, f9778c);
        if (positionedGlyphsShapeTextRun.glyphCount() == 0) {
            return null;
        }
        return positionedGlyphsShapeTextRun.getFont(0);
    }
}
