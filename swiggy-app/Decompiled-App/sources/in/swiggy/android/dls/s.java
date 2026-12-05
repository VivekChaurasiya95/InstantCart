package in.swiggy.android.dls;

import android.graphics.drawable.Drawable;
import in.swiggy.android.dls.textview.DlsTextView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class s extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f45187a;
    public final Drawable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IconAlignment f45188c;

    public s(String str, Drawable drawable, IconAlignment iconAlignment) {
        str.getClass();
        drawable.getClass();
        iconAlignment.getClass();
        this.f45187a = str;
        this.b = drawable;
        this.f45188c = iconAlignment;
    }

    @Override // in.swiggy.android.dls.u
    public final String a() {
        return this.f45187a;
    }

    @Override // in.swiggy.android.dls.u
    public final void b(DlsTextView dlsTextView) {
        dlsTextView.getClass();
        IconAlignment iconAlignment = IconAlignment.Start;
        Drawable drawable = this.b;
        IconAlignment iconAlignment2 = this.f45188c;
        Drawable drawable2 = iconAlignment2 == iconAlignment ? drawable : null;
        if (iconAlignment2 != IconAlignment.End) {
            drawable = null;
        }
        dlsTextView.setCompoundDrawablesWithIntrinsicBounds(drawable2, (Drawable) null, drawable, (Drawable) null);
        dlsTextView.setText(this.f45187a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Intrinsics.e(this.f45187a, sVar.f45187a) && Intrinsics.e(this.b, sVar.b) && this.f45188c == sVar.f45188c;
    }

    public final int hashCode() {
        return this.f45188c.hashCode() + ((this.b.hashCode() + (this.f45187a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "WithIcon(text=" + this.f45187a + ", icon=" + this.b + ", iconAlignment=" + this.f45188c + ")";
    }
}
