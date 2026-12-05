package androidx.core.graphics;

import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class n extends m {
    @Override // androidx.core.graphics.m
    public final Font M0(androidx.core.provider.h hVar) {
        Font fontE;
        Uri uri = hVar.f9828a;
        boolean zEquals = Objects.equals(uri.getScheme(), "systemfont");
        String str = hVar.f9831e;
        String authority = zEquals ? uri.getAuthority() : null;
        if (authority != null) {
            Typeface typefaceCreate = Typeface.create(authority, 0);
            Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
            if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
                typefaceCreate = null;
            }
            if (typefaceCreate != null && (fontE = h.e(typefaceCreate)) != null) {
                if (TextUtils.isEmpty(str)) {
                    return fontE;
                }
                try {
                    return new Font.Builder(fontE).setFontVariationSettings(str).build();
                } catch (IOException unused) {
                    Log.e("TypefaceCompatApi31Impl", "Failed to clone Font instance. Fall back to provider font.");
                    return null;
                }
            }
        }
        return null;
    }
}
