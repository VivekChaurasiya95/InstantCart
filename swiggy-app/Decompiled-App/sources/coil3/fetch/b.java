package coil3.fetch;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.util.TypedValue;
import android.webkit.MimeTypeMap;
import coil3.decode.DataSource;
import coil3.decode.m;
import coil3.decode.p;
import coil3.request.l;
import coil3.size.Precision;
import coil3.t;
import com.facebook.internal.x;
import com.google.firebase.sessions.settings.RemoteSettings;
import java.io.IOException;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.io.encoding.Base64$PaddingOption;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import okio.e0;
import okio.k0;
import okio.o;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13595a;
    public final t b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f13596c;

    public /* synthetic */ b(t tVar, l lVar, int i2) {
        this.f13595a = i2;
        this.b = tVar;
        this.f13596c = lVar;
    }

    /* JADX WARN: Code duplicated, block: B:144:0x034f  */
    /* JADX WARN: Code duplicated, block: B:209:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:21:0x0070  */
    @Override // coil3.fetch.i
    public final Object a(kotlin.coroutines.d dVar) throws XmlPullParserException, IOException {
        String mimeTypeFromExtension;
        int i2;
        int i3;
        int i4;
        byte[] bArr;
        int i5;
        boolean z;
        Object obj;
        int i6;
        Integer intOrNull;
        String mimeTypeFromExtension2;
        Drawable drawable;
        int i7 = this.f13595a;
        char c2 = 6;
        int i8 = 0;
        t tVar = this.b;
        l lVar = this.f13596c;
        String mimeTypeFromExtension3 = null;
        switch (i7) {
            case 0:
                String strB0 = CollectionsKt.b0(CollectionsKt.P(coil3.l.c(tVar), 1), RemoteSettings.FORWARD_SLASH_STRING, null, null, null, 62);
                p pVar = new p(new k0(x.G0(lVar.f13830a.getAssets().open(strB0))), lVar.f13834f, new coil3.decode.a(strB0));
                if (StringsKt.T(strB0)) {
                    mimeTypeFromExtension = null;
                } else {
                    String strO0 = StringsKt.o0(StringsKt.o0(strB0, '#'), '?');
                    String strK0 = StringsKt.k0(FilenameUtils.EXTENSION_SEPARATOR, StringsKt.k0(IOUtils.DIR_SEPARATOR_UNIX, strO0, strO0), "");
                    if (StringsKt.T(strK0)) {
                        mimeTypeFromExtension = null;
                    } else {
                        String lowerCase = strK0.toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        mimeTypeFromExtension = (String) coil3.util.i.f13888a.get(lowerCase);
                        if (mimeTypeFromExtension == null) {
                            mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase);
                        }
                    }
                }
                return new k(pVar, mimeTypeFromExtension, DataSource.DISK);
            case 1:
                String str = tVar.f13870a;
                String str2 = tVar.f13870a;
                int iR = StringsKt.R(str, ";base64,", 0, false, 6);
                if (iR == -1) {
                    kotlinx.io.a.g(tVar, "invalid data uri: ");
                    return null;
                }
                int iQ = StringsKt.Q(str2, ':', 0, 6);
                if (iQ == -1) {
                    kotlinx.io.a.g(tVar, "invalid data uri: ");
                    return null;
                }
                String strSubstring = str2.substring(iQ + 1, iR);
                kotlin.io.encoding.a aVar = kotlin.io.encoding.b.f87396f;
                int i9 = iR + 8;
                int length = str2.length();
                aVar.getClass();
                Base64$PaddingOption base64$PaddingOption = aVar.f87400d;
                boolean z2 = aVar.b;
                int length2 = str2.length();
                kotlin.collections.c cVar = kotlin.collections.f.Companion;
                cVar.getClass();
                kotlin.collections.c.a(i9, length, length2);
                byte[] bytes = str2.substring(i9, length).getBytes(Charsets.f87536e);
                bytes.getClass();
                int length3 = bytes.length;
                int length4 = bytes.length;
                cVar.getClass();
                kotlin.collections.c.a(0, length3, length4);
                int i10 = -2;
                if (length3 == 0) {
                    i4 = 0;
                } else {
                    if (length3 == 1) {
                        com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.i(length3, "Input should have at least 2 symbols for Base64 decoding, startIndex: 0, endIndex: "));
                        return null;
                    }
                    if (z2) {
                        i3 = length3;
                        int i11 = 0;
                        while (true) {
                            char c3 = c2;
                            if (i11 < length3) {
                                int i12 = kotlin.io.encoding.c.b[bytes[i11] & 255];
                                if (i12 < 0) {
                                    if (i12 == -2) {
                                        i3 -= length3 - i11;
                                    } else {
                                        i3--;
                                    }
                                }
                                i11++;
                                c2 = c3;
                            }
                        }
                    } else {
                        if (bytes[length3 - 1] == 61) {
                            i3 = length3 - 1;
                            if (bytes[length3 - 2] == 61) {
                                i3 = length3 - 2;
                            }
                        } else {
                            i2 = length3;
                        }
                        i4 = (int) ((((long) i2) * 6) / 8);
                    }
                    i2 = i3;
                    i4 = (int) ((((long) i2) * 6) / 8);
                }
                byte[] bArr2 = new byte[i4];
                int[] iArr = aVar.f87398a ? kotlin.io.encoding.c.f87404d : kotlin.io.encoding.c.b;
                int i13 = -8;
                int i14 = 0;
                int i15 = 0;
                int i16 = -8;
                while (true) {
                    if (i14 < length3) {
                        if (i16 != i13 || (i6 = i14 + 3) >= length3) {
                            bArr = bytes;
                        } else {
                            bArr = bytes;
                            int i17 = i14 + 4;
                            int i18 = (iArr[bArr[i14 + 2] & 255] << 6) | (iArr[bytes[i14] & 255] << 18) | (iArr[bArr[i14 + 1] & 255] << 12) | iArr[bArr[i6] & 255];
                            if (i18 >= 0) {
                                bArr2[i8] = (byte) (i18 >> 16);
                                int i19 = i8 + 2;
                                bArr2[i8 + 1] = (byte) (i18 >> 8);
                                i8 += 3;
                                bArr2[i19] = (byte) i18;
                                i14 = i17;
                            }
                            bytes = bArr;
                            i10 = -2;
                            i13 = -8;
                        }
                        int i20 = bArr[i14] & 255;
                        int i21 = iArr[i20];
                        if (i21 < 0) {
                            if (i21 == -2) {
                                if (i16 == -8) {
                                    com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.i(i14, "Redundant pad character at index "));
                                } else if (i16 != -6) {
                                    if (i16 != -4) {
                                        if (i16 == -2) {
                                            i14++;
                                            z = true;
                                            i5 = -2;
                                        } else {
                                            defpackage.e.f("Unreachable");
                                        }
                                    } else if (base64$PaddingOption != Base64$PaddingOption.ABSENT) {
                                        int i22 = i14 + 1;
                                        if (z2) {
                                            while (i22 < length3) {
                                                if (kotlin.io.encoding.c.b[bArr[i22] & 255] == -1) {
                                                    i22++;
                                                }
                                            }
                                        }
                                        if (i22 == length3 || bArr[i22] != 61) {
                                            com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.i(i22, "Missing one pad character at index "));
                                        } else {
                                            i14 = i22 + 1;
                                            z = true;
                                            i5 = -2;
                                        }
                                    } else {
                                        com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.i(i14, "The padding option is set to ABSENT, but the input has a pad character at index "));
                                    }
                                } else if (base64$PaddingOption != Base64$PaddingOption.ABSENT) {
                                    i14++;
                                    z = true;
                                    i5 = -2;
                                } else {
                                    com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.i(i14, "The padding option is set to ABSENT, but the input has a pad character at index "));
                                }
                            } else if (z2) {
                                i14++;
                            } else {
                                StringBuilder sb = new StringBuilder("Invalid symbol '");
                                sb.append((char) i20);
                                sb.append("'(");
                                String string = Integer.toString(i20, CharsKt.checkRadix(8));
                                string.getClass();
                                sb.append(string);
                                com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.u(sb, ") at index ", i14));
                            }
                            return null;
                        }
                        i14++;
                        i15 = (i15 << 6) | i21;
                        int i23 = i16 + 6;
                        if (i23 >= 0) {
                            bArr2[i8] = (byte) (i15 >>> i23);
                            i15 &= (1 << i23) - 1;
                            i16 -= 2;
                            i8++;
                        } else {
                            i16 = i23;
                        }
                        bytes = bArr;
                        i10 = -2;
                        i13 = -8;
                    } else {
                        bArr = bytes;
                        i5 = i10;
                        z = false;
                    }
                }
                if (i16 == i5) {
                    obj = null;
                    com.google.gson.internal.c.t("The last unit of input does not have enough bits");
                } else {
                    if (i16 != -8 && !z && base64$PaddingOption == Base64$PaddingOption.PRESENT) {
                        com.google.gson.internal.c.t("The padding option is set to PRESENT, but the input is not properly padded");
                        return null;
                    }
                    if (i15 == 0) {
                        if (z2) {
                            while (i14 < length3) {
                                if (kotlin.io.encoding.c.b[bArr[i14] & 255] == -1) {
                                    i14++;
                                }
                            }
                        }
                        if (i14 < length3) {
                            int i24 = bArr[i14] & 255;
                            char c4 = (char) i24;
                            String string2 = Integer.toString(i24, CharsKt.checkRadix(8));
                            string2.getClass();
                            StringBuilder sb2 = new StringBuilder("Symbol '");
                            sb2.append(c4);
                            sb2.append("'(");
                            sb2.append(string2);
                            sb2.append(") at index ");
                            sb2.append(i14 - 1);
                            sb2.append(" is prohibited after the pad character");
                            throw new IllegalArgumentException(sb2.toString());
                        }
                        if (i8 == i4) {
                            okio.f fVar = new okio.f();
                            fVar.write(bArr2, 0, i4);
                            return new k(new p(fVar, lVar.f13834f, null), strSubstring, DataSource.MEMORY);
                        }
                        obj = null;
                        defpackage.e.f("Check failed.");
                    } else {
                        obj = null;
                        com.google.gson.internal.c.t("The pad bits must be zeros");
                    }
                }
                return obj;
            case 2:
                String str3 = e0.b;
                String strB = coil3.l.b(tVar);
                if (strB == null) {
                    defpackage.e.f("filePath == null");
                    return null;
                }
                e0 e0VarF = in.swiggy.dls.componentkit.view.recycler.c.f(strB, false);
                m mVarD = in.swiggy.android.notificationkit.processors.b.d(e0VarF, lVar.f13834f, null, null, 28);
                String strK1 = StringsKt.k0(FilenameUtils.EXTENSION_SEPARATOR, e0VarF.b(), "");
                if (!StringsKt.T(strK1)) {
                    String lowerCase2 = strK1.toLowerCase(Locale.ROOT);
                    lowerCase2.getClass();
                    mimeTypeFromExtension3 = (String) coil3.util.i.f13888a.get(lowerCase2);
                    if (mimeTypeFromExtension3 == null) {
                        mimeTypeFromExtension3 = MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase2);
                    }
                }
                return new k(mVarD, mimeTypeFromExtension3, DataSource.DISK);
            case 3:
                String str4 = tVar.f13873e;
                if (str4 == null) {
                    str4 = "";
                }
                int iQ2 = StringsKt.Q(str4, '!', 0, 6);
                if (iQ2 == -1) {
                    kotlinx.io.a.g(tVar, "Invalid jar:file URI: ");
                    return null;
                }
                String str5 = e0.b;
                e0 e0VarF2 = in.swiggy.dls.componentkit.view.recycler.c.f(str4.substring(0, iQ2), false);
                e0 e0VarF3 = in.swiggy.dls.componentkit.view.recycler.c.f(str4.substring(iQ2 + 1, str4.length()), false);
                o oVar = lVar.f13834f;
                oVar.getClass();
                m mVarD2 = in.swiggy.android.notificationkit.processors.b.d(e0VarF3, okio.internal.l.e(e0VarF2, oVar, new kotlinx.datetime.internal.format.parser.k(2)), null, null, 28);
                String strK2 = StringsKt.k0(FilenameUtils.EXTENSION_SEPARATOR, e0VarF3.b(), "");
                if (!StringsKt.T(strK2)) {
                    String lowerCase3 = strK2.toLowerCase(Locale.ROOT);
                    lowerCase3.getClass();
                    mimeTypeFromExtension3 = (String) coil3.util.i.f13888a.get(lowerCase3);
                    if (mimeTypeFromExtension3 == null) {
                        mimeTypeFromExtension3 = MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase3);
                    }
                }
                return new k(mVarD2, mimeTypeFromExtension3, DataSource.DISK);
            default:
                String str6 = tVar.f13872d;
                if (str6 != null) {
                    if (StringsKt.T(str6)) {
                        str6 = null;
                    }
                    if (str6 != null) {
                        String str7 = (String) CollectionsKt.d0(coil3.l.c(tVar));
                        if (str7 == null || (intOrNull = StringsKt.toIntOrNull(str7)) == null) {
                            com.facebook.appevents.h.j(tVar, "Invalid android.resource URI: ");
                            return null;
                        }
                        int iIntValue = intOrNull.intValue();
                        Context context = lVar.f13830a;
                        Resources resources = str6.equals(context.getPackageName()) ? context.getResources() : context.getPackageManager().getResourcesForApplication(str6);
                        TypedValue typedValue = new TypedValue();
                        resources.getValue(iIntValue, typedValue, true);
                        String string3 = typedValue.string.toString();
                        if (StringsKt.T(string3)) {
                            mimeTypeFromExtension2 = null;
                        } else {
                            String strO1 = StringsKt.o0(StringsKt.o0(string3, '#'), '?');
                            String strK3 = StringsKt.k0(FilenameUtils.EXTENSION_SEPARATOR, StringsKt.k0(IOUtils.DIR_SEPARATOR_UNIX, strO1, strO1), "");
                            if (StringsKt.T(strK3)) {
                                mimeTypeFromExtension2 = null;
                            } else {
                                String lowerCase4 = strK3.toLowerCase(Locale.ROOT);
                                lowerCase4.getClass();
                                mimeTypeFromExtension2 = (String) coil3.util.i.f13888a.get(lowerCase4);
                                if (mimeTypeFromExtension2 == null) {
                                    mimeTypeFromExtension2 = MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase4);
                                }
                            }
                        }
                        if (!Intrinsics.e(mimeTypeFromExtension2, "text/xml")) {
                            return new k(new p(new k0(x.G0(resources.openRawResource(iIntValue, new TypedValue()))), lVar.f13834f, new coil3.decode.o(str6, iIntValue)), mimeTypeFromExtension2, DataSource.DISK);
                        }
                        if (str6.equals(context.getPackageName())) {
                            drawable = com.bumptech.glide.e.q(context, iIntValue);
                            if (drawable == null) {
                                androidx.work.impl.model.p.g(androidx.camera.camera2.internal.l.i(iIntValue, "Invalid resource ID: "));
                                return null;
                            }
                        } else {
                            XmlResourceParser xml = resources.getXml(iIntValue);
                            int next = xml.next();
                            while (next != 2 && next != 1) {
                                next = xml.next();
                            }
                            if (next != 2) {
                                throw new XmlPullParserException("No start tag found.");
                            }
                            Resources.Theme theme = context.getTheme();
                            ThreadLocal threadLocal = androidx.core.content.res.m.f9736a;
                            drawable = resources.getDrawable(iIntValue, theme);
                            if (drawable == null) {
                                androidx.work.impl.model.p.g(androidx.camera.camera2.internal.l.i(iIntValue, "Invalid resource ID: "));
                                return null;
                            }
                        }
                        Drawable bitmapDrawable = drawable;
                        Bitmap.Config[] configArr = coil3.util.l.f13891a;
                        boolean z3 = (bitmapDrawable instanceof VectorDrawable) || (bitmapDrawable instanceof androidx.vectordrawable.graphics.drawable.p);
                        if (z3) {
                            bitmapDrawable = new BitmapDrawable(context.getResources(), in.swiggy.android.swiggylynx.utils.f.i(bitmapDrawable, (Bitmap.Config) in.swiggy.android.feature.home.bookinghud.f.v(lVar, coil3.request.h.b), lVar.b, lVar.f13831c, (coil3.size.f) in.swiggy.android.feature.home.bookinghud.f.v(lVar, coil3.request.g.b), lVar.f13832d == Precision.INEXACT));
                        }
                        return new j(in.swiggy.android.listingkit.e.n(bitmapDrawable), z3, DataSource.DISK);
                    }
                }
                com.facebook.appevents.h.j(tVar, "Invalid android.resource URI: ");
                return null;
        }
    }
}
