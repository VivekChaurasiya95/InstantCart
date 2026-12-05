package in.swiggy.android.widget.dynamic.widget.compose.kit;

import androidx.lifecycle.LiveData;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.widget.compose.kit.c2;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f71244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LiveData f71245d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f71246e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map f71247f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function1 f71248g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f71249h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f71250i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Function1 f71251j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Function1 f71252k;

    public e(String str, LiveData liveData, Function1 function1, Map map, Function1 function2, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, Function1 function3, Function1 function4) {
        str.getClass();
        liveData.getClass();
        function1.getClass();
        map.getClass();
        function2.getClass();
        aVar.getClass();
        this.f71244c = str;
        this.f71245d = liveData;
        this.f71246e = function1;
        this.f71247f = map;
        this.f71248g = function2;
        this.f71249h = aVar;
        this.f71250i = aVar2;
        this.f71251j = function3;
        this.f71252k = function4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f71244c, eVar.f71244c) && Intrinsics.e(this.f71245d, eVar.f71245d) && Intrinsics.e(this.f71246e, eVar.f71246e) && Intrinsics.e(this.f71247f, eVar.f71247f) && Intrinsics.e(this.f71248g, eVar.f71248g) && Intrinsics.e(this.f71249h, eVar.f71249h) && Intrinsics.e(this.f71250i, eVar.f71250i) && Intrinsics.e(this.f71251j, eVar.f71251j) && Intrinsics.e(this.f71252k, eVar.f71252k);
    }

    public final int hashCode() {
        int iC = h.c(this.f71250i, h.c(this.f71249h, androidx.activity.a.b(androidx.activity.a.d(this.f71247f, androidx.activity.a.b((this.f71245d.hashCode() + (this.f71244c.hashCode() * 31)) * 31, 31, this.f71246e), 31), 31, this.f71248g), 31), 31);
        Function1 function1 = this.f71251j;
        int iHashCode = (iC + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function1 function2 = this.f71252k;
        return iHashCode + (function2 != null ? function2.hashCode() : 0);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f71250i;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f71244c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f71249h;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DynamicWidgetUiItem(id=");
        sb.append(this.f71244c);
        sb.append(", dataModel=");
        sb.append(this.f71245d);
        sb.append(", viewContextProvider=");
        sb.append(this.f71246e);
        sb.append(", propertyMap=");
        sb.append(this.f71247f);
        sb.append(", loadTemplate=");
        sb.append(this.f71248g);
        sb.append(", widthDimension=");
        sb.append(this.f71249h);
        sb.append(", heightDimension=");
        sb.append(this.f71250i);
        sb.append(", onDynamicWidgetEvent=");
        sb.append(this.f71251j);
        sb.append(", onFullVisibilityChanged=");
        return androidx.activity.a.q(sb, this.f71252k, ")");
    }
}
