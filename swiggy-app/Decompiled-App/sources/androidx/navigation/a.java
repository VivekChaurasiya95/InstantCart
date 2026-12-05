package androidx.navigation;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.net.Uri;
import android.util.AttributeSet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends a0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Intent f10940g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f10941h;

    public a(b bVar) {
        super(bVar);
    }

    public static String k(Context context, String str) {
        if (str == null) {
            return null;
        }
        String packageName = context.getPackageName();
        packageName.getClass();
        return kotlin.text.x.t(str, "${applicationId}", packageName, false);
    }

    @Override // androidx.navigation.a0
    public final boolean equals(Object obj) {
        boolean zFilterEquals;
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof a) && super.equals(obj)) {
            Intent intent = this.f10940g;
            if (intent != null) {
                zFilterEquals = intent.filterEquals(((a) obj).f10940g);
            } else {
                zFilterEquals = ((a) obj).f10940g == null;
            }
            if (zFilterEquals && Intrinsics.e(this.f10941h, ((a) obj).f10941h)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.navigation.a0
    public final void h(Context context, AttributeSet attributeSet) {
        super.h(context, attributeSet);
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, v0.ActivityNavigator);
        typedArrayObtainAttributes.getClass();
        String strK = k(context, typedArrayObtainAttributes.getString(v0.ActivityNavigator_targetPackage));
        if (this.f10940g == null) {
            this.f10940g = new Intent();
        }
        Intent intent = this.f10940g;
        intent.getClass();
        intent.setPackage(strK);
        String string = typedArrayObtainAttributes.getString(v0.ActivityNavigator_android_name);
        if (string != null) {
            if (string.charAt(0) == '.') {
                string = context.getPackageName() + string;
            }
            ComponentName componentName = new ComponentName(context, string);
            if (this.f10940g == null) {
                this.f10940g = new Intent();
            }
            Intent intent2 = this.f10940g;
            intent2.getClass();
            intent2.setComponent(componentName);
        }
        String string2 = typedArrayObtainAttributes.getString(v0.ActivityNavigator_action);
        if (this.f10940g == null) {
            this.f10940g = new Intent();
        }
        Intent intent3 = this.f10940g;
        intent3.getClass();
        intent3.setAction(string2);
        String strK2 = k(context, typedArrayObtainAttributes.getString(v0.ActivityNavigator_data));
        if (strK2 != null) {
            Uri uri = Uri.parse(strK2);
            if (this.f10940g == null) {
                this.f10940g = new Intent();
            }
            Intent intent4 = this.f10940g;
            intent4.getClass();
            intent4.setData(uri);
        }
        this.f10941h = k(context, typedArrayObtainAttributes.getString(v0.ActivityNavigator_dataPattern));
        typedArrayObtainAttributes.recycle();
    }

    @Override // androidx.navigation.a0
    public final int hashCode() {
        int iHashCode = super.hashCode() * 31;
        Intent intent = this.f10940g;
        int iFilterHashCode = (iHashCode + (intent != null ? intent.filterHashCode() : 0)) * 31;
        String str = this.f10941h;
        return iFilterHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String i() {
        return this.f10941h;
    }

    public final Intent j() {
        return this.f10940g;
    }

    @Override // androidx.navigation.a0
    public final String toString() {
        Intent intent = this.f10940g;
        ComponentName component = intent != null ? intent.getComponent() : null;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        if (component != null) {
            sb.append(" class=");
            sb.append(component.getClassName());
        } else {
            Intent intent2 = this.f10940g;
            String action = intent2 != null ? intent2.getAction() : null;
            if (action != null) {
                sb.append(" action=");
                sb.append(action);
            }
        }
        return sb.toString();
    }
}
