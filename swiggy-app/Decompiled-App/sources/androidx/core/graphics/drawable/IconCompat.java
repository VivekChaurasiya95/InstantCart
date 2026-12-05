package androidx.core.graphics.drawable;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.activity.result.contract.e;
import androidx.appcompat.app.d0;
import androidx.core.view.d2;
import androidx.versionedparcelable.CustomVersionedParcelable;
import com.facebook.appevents.h;
import com.google.android.play.core.splitinstall.l;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.internal.c;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final PorterDuff.Mode f9755k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9756a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f9757c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Parcelable f9758d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9759e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9760f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f9761g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f9762h = f9755k;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f9763i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f9764j;

    public IconCompat(int i2) {
        this.f9756a = i2;
    }

    public static IconCompat a(Bundle bundle) {
        int i2 = bundle.getInt("type");
        IconCompat iconCompat = new IconCompat(i2);
        iconCompat.f9759e = bundle.getInt("int1");
        iconCompat.f9760f = bundle.getInt("int2");
        iconCompat.f9764j = bundle.getString("string1");
        if (bundle.containsKey("tint_list")) {
            iconCompat.f9761g = (ColorStateList) bundle.getParcelable("tint_list");
        }
        if (bundle.containsKey("tint_mode")) {
            iconCompat.f9762h = PorterDuff.Mode.valueOf(bundle.getString("tint_mode"));
        }
        switch (i2) {
            case -1:
            case 1:
            case 5:
                iconCompat.b = bundle.getParcelable("obj");
                return iconCompat;
            case 0:
            default:
                Log.w("IconCompat", "Unknown type " + i2);
                return null;
            case 2:
            case 4:
            case 6:
                iconCompat.b = bundle.getString("obj");
                return iconCompat;
            case 3:
                iconCompat.b = bundle.getByteArray("obj");
                return iconCompat;
        }
    }

    public static IconCompat b(Icon icon) {
        icon.getClass();
        int iV = l.v(icon);
        if (iV == 2) {
            return e(null, l.u(icon), l.t(icon));
        }
        if (iV == 4) {
            Uri uriW = l.w(icon);
            uriW.getClass();
            String string = uriW.toString();
            string.getClass();
            IconCompat iconCompat = new IconCompat(4);
            iconCompat.b = string;
            return iconCompat;
        }
        if (iV != 6) {
            IconCompat iconCompat2 = new IconCompat(-1);
            iconCompat2.b = icon;
            return iconCompat2;
        }
        Uri uriW2 = l.w(icon);
        uriW2.getClass();
        String string2 = uriW2.toString();
        string2.getClass();
        IconCompat iconCompat3 = new IconCompat(6);
        iconCompat3.b = string2;
        return iconCompat3;
    }

    public static Bitmap c(Bitmap bitmap, boolean z) {
        int iMin = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(3);
        float f2 = iMin;
        float f3 = 0.5f * f2;
        float f4 = 0.9166667f * f3;
        if (z) {
            float f5 = 0.010416667f * f2;
            paint.setColor(0);
            paint.setShadowLayer(f5, b.DEFAULT_ASPECT_RATIO, f2 * 0.020833334f, 1023410176);
            canvas.drawCircle(f3, f3, f4, paint);
            paint.setShadowLayer(f5, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, 503316480);
            canvas.drawCircle(f3, f3, f4, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - iMin)) / 2.0f, (-(bitmap.getHeight() - iMin)) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f3, f3, f4, paint);
        canvas.setBitmap(null);
        return bitmapCreateBitmap;
    }

    public static IconCompat d(Bitmap bitmap) {
        bitmap.getClass();
        IconCompat iconCompat = new IconCompat(1);
        iconCompat.b = bitmap;
        return iconCompat;
    }

    public static IconCompat e(Resources resources, String str, int i2) {
        str.getClass();
        if (i2 == 0) {
            c.t("Drawable resource ID must not be 0");
            return null;
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.f9759e = i2;
        if (resources != null) {
            try {
                iconCompat.b = resources.getResourceName(i2);
            } catch (Resources.NotFoundException unused) {
                c.t("Icon resource cannot be found");
                return null;
            }
        } else {
            iconCompat.b = str;
        }
        iconCompat.f9764j = str;
        return iconCompat;
    }

    public final int f() {
        int i2 = this.f9756a;
        if (i2 == -1) {
            return l.t(this.b);
        }
        if (i2 == 2) {
            return this.f9759e;
        }
        h.j(this, "called getResId() on ");
        return 0;
    }

    public final String g() {
        int i2 = this.f9756a;
        if (i2 == -1) {
            return l.u(this.b);
        }
        if (i2 == 2) {
            String str = this.f9764j;
            return (str == null || TextUtils.isEmpty(str)) ? ((String) this.b).split(":", -1)[0] : this.f9764j;
        }
        h.j(this, "called getResPackage() on ");
        return null;
    }

    public final Uri h() {
        int i2 = this.f9756a;
        if (i2 == -1) {
            return l.w(this.b);
        }
        if (i2 == 4 || i2 == 6) {
            return Uri.parse((String) this.b);
        }
        h.j(this, "called getUri() on ");
        return null;
    }

    public final Icon i(Context context) {
        Icon iconCreateWithBitmap;
        InputStream inputStreamOpenInputStream;
        switch (this.f9756a) {
            case -1:
                return (Icon) this.b;
            case 0:
            default:
                c.t("Unknown type");
                return null;
            case 1:
                iconCreateWithBitmap = Icon.createWithBitmap((Bitmap) this.b);
                break;
            case 2:
                iconCreateWithBitmap = Icon.createWithResource(g(), this.f9759e);
                break;
            case 3:
                iconCreateWithBitmap = Icon.createWithData((byte[]) this.b, this.f9759e, this.f9760f);
                break;
            case 4:
                iconCreateWithBitmap = Icon.createWithContentUri((String) this.b);
                break;
            case 5:
                int i2 = Build.VERSION.SDK_INT;
                Object obj = this.b;
                iconCreateWithBitmap = i2 < 26 ? Icon.createWithBitmap(c((Bitmap) obj, false)) : d0.l((Bitmap) obj);
                break;
            case 6:
                if (Build.VERSION.SDK_INT >= 30) {
                    iconCreateWithBitmap = e.b(h());
                } else {
                    if (context == null) {
                        d2.q(h(), "Context is required to resolve the file uri of the icon: ");
                        return null;
                    }
                    Uri uriH = h();
                    String scheme = uriH.getScheme();
                    if (FirebaseAnalytics.Param.CONTENT.equals(scheme) || "file".equals(scheme)) {
                        try {
                            inputStreamOpenInputStream = context.getContentResolver().openInputStream(uriH);
                        } catch (Exception e2) {
                            Log.w("IconCompat", "Unable to load image from URI: " + uriH, e2);
                            inputStreamOpenInputStream = null;
                        }
                    } else {
                        try {
                            inputStreamOpenInputStream = new FileInputStream(new File((String) this.b));
                        } catch (FileNotFoundException e3) {
                            Log.w("IconCompat", "Unable to load image from path: " + uriH, e3);
                            inputStreamOpenInputStream = null;
                        }
                    }
                    if (inputStreamOpenInputStream == null) {
                        d2.n(h(), "Cannot load adaptive icon from uri: ");
                        return null;
                    }
                    if (Build.VERSION.SDK_INT < 26) {
                        iconCreateWithBitmap = Icon.createWithBitmap(c(BitmapFactory.decodeStream(inputStreamOpenInputStream), false));
                    } else {
                        iconCreateWithBitmap = d0.l(BitmapFactory.decodeStream(inputStreamOpenInputStream));
                    }
                }
                break;
        }
        ColorStateList colorStateList = this.f9761g;
        if (colorStateList != null) {
            iconCreateWithBitmap.setTintList(colorStateList);
        }
        PorterDuff.Mode mode = this.f9762h;
        if (mode != f9755k) {
            iconCreateWithBitmap.setTintMode(mode);
        }
        return iconCreateWithBitmap;
    }

    public final String toString() {
        String str;
        if (this.f9756a == -1) {
            return String.valueOf(this.b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        switch (this.f9756a) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case 5:
                str = "BITMAP_MASKABLE";
                break;
            case 6:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb.append(str);
        switch (this.f9756a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.b).getWidth());
                sb.append(ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR);
                sb.append(((Bitmap) this.b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.f9764j);
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(f())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f9759e);
                if (this.f9760f != 0) {
                    sb.append(" off=");
                    sb.append(this.f9760f);
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.b);
                break;
        }
        if (this.f9761g != null) {
            sb.append(" tint=");
            sb.append(this.f9761g);
        }
        if (this.f9762h != f9755k) {
            sb.append(" mode=");
            sb.append(this.f9762h);
        }
        sb.append(")");
        return sb.toString();
    }
}
