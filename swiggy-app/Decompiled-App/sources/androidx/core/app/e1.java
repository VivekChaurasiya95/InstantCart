package androidx.core.app;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.core.graphics.drawable.IconCompat;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f9609a;
    public IconCompat b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f9610c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f9611d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f9612e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f9613f;

    public static e1 a(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("icon");
        CharSequence charSequence = bundle.getCharSequence("name");
        IconCompat iconCompatA = bundle2 != null ? IconCompat.a(bundle2) : null;
        String string = bundle.getString("uri");
        String string2 = bundle.getString(PayU3DS2Constants.KEY);
        boolean z = bundle.getBoolean("isBot");
        boolean z2 = bundle.getBoolean("isImportant");
        e1 e1Var = new e1();
        e1Var.f9609a = charSequence;
        e1Var.b = iconCompatA;
        e1Var.f9610c = string;
        e1Var.f9611d = string2;
        e1Var.f9612e = z;
        e1Var.f9613f = z2;
        return e1Var;
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("name", this.f9609a);
        IconCompat iconCompat = this.b;
        Bundle bundle2 = null;
        if (iconCompat != null) {
            iconCompat.getClass();
            Bundle bundle3 = new Bundle();
            switch (iconCompat.f9756a) {
                case -1:
                    bundle3.putParcelable("obj", (Parcelable) iconCompat.b);
                    break;
                case 0:
                default:
                    com.google.gson.internal.c.t("Invalid icon");
                    return null;
                case 1:
                case 5:
                    bundle3.putParcelable("obj", (Bitmap) iconCompat.b);
                    break;
                case 2:
                case 4:
                case 6:
                    bundle3.putString("obj", (String) iconCompat.b);
                    break;
                case 3:
                    bundle3.putByteArray("obj", (byte[]) iconCompat.b);
                    break;
            }
            bundle3.putInt("type", iconCompat.f9756a);
            bundle3.putInt("int1", iconCompat.f9759e);
            bundle3.putInt("int2", iconCompat.f9760f);
            bundle3.putString("string1", iconCompat.f9764j);
            ColorStateList colorStateList = iconCompat.f9761g;
            if (colorStateList != null) {
                bundle3.putParcelable("tint_list", colorStateList);
            }
            PorterDuff.Mode mode = iconCompat.f9762h;
            if (mode != IconCompat.f9755k) {
                bundle3.putString("tint_mode", mode.name());
            }
            bundle2 = bundle3;
        }
        bundle.putBundle("icon", bundle2);
        bundle.putString("uri", this.f9610c);
        bundle.putString(PayU3DS2Constants.KEY, this.f9611d);
        bundle.putBoolean("isBot", this.f9612e);
        bundle.putBoolean("isImportant", this.f9613f);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof e1)) {
            return false;
        }
        e1 e1Var = (e1) obj;
        String str = this.f9611d;
        String str2 = e1Var.f9611d;
        if (str == null && str2 == null) {
            return Objects.equals(Objects.toString(this.f9609a), Objects.toString(e1Var.f9609a)) && Objects.equals(this.f9610c, e1Var.f9610c) && Boolean.valueOf(this.f9612e).equals(Boolean.valueOf(e1Var.f9612e)) && Boolean.valueOf(this.f9613f).equals(Boolean.valueOf(e1Var.f9613f));
        }
        return Objects.equals(str, str2);
    }

    public final int hashCode() {
        String str = this.f9611d;
        return str != null ? str.hashCode() : Objects.hash(this.f9609a, this.f9610c, Boolean.valueOf(this.f9612e), Boolean.valueOf(this.f9613f));
    }
}
