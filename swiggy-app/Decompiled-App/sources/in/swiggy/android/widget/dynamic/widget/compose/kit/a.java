package in.swiggy.android.widget.dynamic.widget.compose.kit;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f71233a;
    public final LiveData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f71234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f71235d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f71236e;

    public a(String str, MutableLiveData mutableLiveData, Function1 function1, Map map, Function1 function2) {
        str.getClass();
        mutableLiveData.getClass();
        map.getClass();
        this.f71233a = str;
        this.b = mutableLiveData;
        this.f71234c = function1;
        this.f71235d = map;
        this.f71236e = function2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f71233a, aVar.f71233a) && Intrinsics.e(this.b, aVar.b) && this.f71234c.equals(aVar.f71234c) && Intrinsics.e(this.f71235d, aVar.f71235d) && this.f71236e.equals(aVar.f71236e);
    }

    public final int hashCode() {
        return this.f71236e.hashCode() + androidx.activity.a.d(this.f71235d, androidx.activity.a.b((this.b.hashCode() + (this.f71233a.hashCode() * 31)) * 31, 31, this.f71234c), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DwBadgeContent(id=");
        sb.append(this.f71233a);
        sb.append(", dataModel=");
        sb.append(this.b);
        sb.append(", viewContextProvider=");
        sb.append(this.f71234c);
        sb.append(", propertyMap=");
        sb.append(this.f71235d);
        sb.append(", loadTemplate=");
        return androidx.activity.a.q(sb, this.f71236e, ")");
    }
}
