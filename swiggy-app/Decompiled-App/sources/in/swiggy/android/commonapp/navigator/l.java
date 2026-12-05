package in.swiggy.android.commonapp.navigator;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f31368a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Uri f31369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f31370d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Set f31371e;

    public l(Bundle bundle, String str, Uri uri, int i2, int i3) {
        str = (i3 & 2) != 0 ? null : str;
        uri = (i3 & 4) != 0 ? null : uri;
        EmptySet emptySet = EmptySet.f87282a;
        bundle.getClass();
        emptySet.getClass();
        this.f31368a = bundle;
        this.b = str;
        this.f31369c = uri;
        this.f31370d = i2;
        this.f31371e = emptySet;
    }

    public final Uri a() {
        return this.f31369c;
    }

    public final Bundle b() {
        return this.f31368a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(Context context) {
        in.swiggy.android.deeplink.interfaces.e eVar = context instanceof in.swiggy.android.deeplink.interfaces.e ? (in.swiggy.android.deeplink.interfaces.e) context : null;
        String scope = eVar != null ? eVar.getScope() : null;
        if (scope != null) {
            this.f31368a.putString("extra_inherited_mro_cart_scope", scope);
        }
    }

    public final Intent d(Context context, Class cls) {
        context.getClass();
        Intent intent = new Intent(context, (Class<?>) cls);
        intent.setAction(this.b);
        intent.setData(this.f31369c);
        intent.setFlags(this.f31370d);
        intent.putExtras(this.f31368a);
        Iterator it = this.f31371e.iterator();
        while (it.hasNext()) {
            intent.addCategory((String) it.next());
        }
        return intent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.e(this.f31368a, lVar.f31368a) && Intrinsics.e(this.b, lVar.b) && Intrinsics.e(this.f31369c, lVar.f31369c) && this.f31370d == lVar.f31370d && Intrinsics.e(this.f31371e, lVar.f31371e);
    }

    public final int hashCode() {
        int iHashCode = this.f31368a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Uri uri = this.f31369c;
        return this.f31371e.hashCode() + androidx.camera.camera2.internal.l.b(this.f31370d, (iHashCode2 + (uri != null ? uri.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        return "SearchLaunchRequest(extras=" + this.f31368a + ", action=" + this.b + ", data=" + this.f31369c + ", flags=" + this.f31370d + ", categories=" + this.f31371e + ")";
    }
}
