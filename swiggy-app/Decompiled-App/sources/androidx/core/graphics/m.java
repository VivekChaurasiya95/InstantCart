package androidx.core.graphics;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import in.swiggy.android.tejas.r;
import java.io.IOException;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class m extends com.facebook.appevents.c {
    public static Font K0(FontFamily fontFamily, int i2) {
        FontStyle fontStyle = new FontStyle((i2 & 1) != 0 ? 700 : r.ERROR_CODE_BAD_REQUEST, (i2 & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int iN0 = N0(fontStyle, font.getStyle());
        for (int i3 = 1; i3 < fontFamily.getSize(); i3++) {
            Font font2 = fontFamily.getFont(i3);
            int iN1 = N0(fontStyle, font2.getStyle());
            if (iN1 < iN0) {
                font = font2;
                iN0 = iN1;
            }
        }
        return font;
    }

    public static int N0(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    public final FontFamily L0(androidx.core.provider.h[] hVarArr, ContentResolver contentResolver) {
        Font fontBuild;
        FontFamily.Builder builder = null;
        for (androidx.core.provider.h hVar : hVarArr) {
            if (Objects.equals(hVar.f9828a.getScheme(), "systemfont")) {
                fontBuild = M0(hVar);
            } else {
                try {
                    Uri uri = hVar.f9828a;
                    String str = hVar.f9831e;
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uri, "r", null);
                    if (parcelFileDescriptorOpenFileDescriptor == null) {
                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        }
                        fontBuild = null;
                    } else {
                        try {
                            Font.Builder ttcIndex = new Font.Builder(parcelFileDescriptorOpenFileDescriptor).setWeight(hVar.f9829c).setSlant(hVar.f9830d ? 1 : 0).setTtcIndex(hVar.b);
                            if (!TextUtils.isEmpty(str)) {
                                ttcIndex.setFontVariationSettings(str);
                            }
                            fontBuild = ttcIndex.build();
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } catch (Throwable th) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                } catch (IOException e2) {
                    Log.w("TypefaceCompatApi29Impl", "Font load failed", e2);
                }
            }
            if (fontBuild != null) {
                if (builder == null) {
                    builder = new FontFamily.Builder(fontBuild);
                } else {
                    builder.addFont(fontBuild);
                }
            }
        }
        if (builder == null) {
            return null;
        }
        return builder.build();
    }

    public Font M0(androidx.core.provider.h hVar) {
        throw new UnsupportedOperationException("Getting font from Typeface is not supported before API31");
    }

    @Override // com.facebook.appevents.c
    public final Typeface k(Context context, androidx.core.content.res.e eVar, Resources resources, int i2) {
        try {
            FontFamily.Builder builder = null;
            for (androidx.core.content.res.f fVar : eVar.a()) {
                try {
                    Font fontBuild = new Font.Builder(resources, fVar.a()).setWeight(fVar.d()).setSlant(fVar.e() ? 1 : 0).setTtcIndex(fVar.b()).setFontVariationSettings(fVar.c()).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(fontBuild);
                    } else {
                        builder.addFont(fontBuild);
                    }
                } catch (IOException unused) {
                }
            }
            if (builder == null) {
                return null;
            }
            FontFamily fontFamilyBuild = builder.build();
            return new Typeface.CustomFallbackBuilder(fontFamilyBuild).setStyle(K0(fontFamilyBuild, i2).getStyle()).build();
        } catch (Exception e2) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e2);
            return null;
        }
    }

    @Override // com.facebook.appevents.c
    public final Typeface l(Context context, androidx.core.provider.h[] hVarArr, int i2) {
        try {
            FontFamily fontFamilyL0 = L0(hVarArr, context.getContentResolver());
            if (fontFamilyL0 == null) {
                return null;
            }
            return new Typeface.CustomFallbackBuilder(fontFamilyL0).setStyle(K0(fontFamilyL0, i2).getStyle()).build();
        } catch (Exception e2) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e2);
            return null;
        }
    }

    @Override // com.facebook.appevents.c
    public final Typeface m(Context context, List list, int i2) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily fontFamilyL0 = L0((androidx.core.provider.h[]) list.get(0), contentResolver);
            if (fontFamilyL0 == null) {
                return null;
            }
            Typeface.CustomFallbackBuilder customFallbackBuilder = new Typeface.CustomFallbackBuilder(fontFamilyL0);
            for (int i3 = 1; i3 < list.size(); i3++) {
                FontFamily fontFamilyL1 = L0((androidx.core.provider.h[]) list.get(i3), contentResolver);
                if (fontFamilyL1 != null) {
                    customFallbackBuilder.addCustomFallback(fontFamilyL1);
                }
            }
            return customFallbackBuilder.setStyle(K0(fontFamilyL0, i2).getStyle()).build();
        } catch (Exception e2) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e2);
            return null;
        }
    }

    @Override // com.facebook.appevents.c
    public final Typeface n(Context context, Resources resources, int i2, String str, int i3) {
        try {
            Font fontBuild = new Font.Builder(resources, i2).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(fontBuild).build()).setStyle(fontBuild.getStyle()).build();
        } catch (Exception e2) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e2);
            return null;
        }
    }
}
