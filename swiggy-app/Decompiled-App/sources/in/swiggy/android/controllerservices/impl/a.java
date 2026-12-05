package in.swiggy.android.controllerservices.impl;

import android.view.View;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.m;
import androidx.databinding.n;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.f;
import in.swiggy.android.discovery.viewmodels.e;
import in.swiggy.android.food.utils.k;
import in.swiggy.android.view.filtergroup.FilterGroup;
import in.swiggy.dls.componentkit.databinding.a2;
import in.swiggy.dls.componentkit.restaurantcard.RestaurantCardItem;
import java.io.File;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39079a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f39080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f39081d;

    public /* synthetic */ a(int i2, Object obj, Object obj2, Object obj3) {
        this.f39079a = i2;
        this.b = obj;
        this.f39080c = obj2;
        this.f39081d = obj3;
    }

    @Override // androidx.databinding.m
    public final void d(int i2, n nVar) {
        String absolutePath;
        FilterGroup filterGroupE;
        int i3 = this.f39079a;
        Object obj = this.f39081d;
        Object obj2 = this.f39080c;
        Object obj3 = this.b;
        switch (i3) {
            case 0:
                in.swiggy.android.menupage.service.a aVar = (in.swiggy.android.menupage.service.a) obj3;
                File externalFilesDir = ((b) obj2).f39082a.getExternalFilesDir("/File");
                if (externalFilesDir == null || (absolutePath = externalFilesDir.getAbsolutePath()) == null) {
                    absolutePath = "";
                }
                aVar.invoke(absolutePath + File.separator + ((String) obj));
                break;
            case 1:
                Pair pair = (Pair) ((e) obj).e2.b;
                View viewF = ((k) obj3).f((RecyclerView) obj2);
                if (viewF != null && (filterGroupE = k.e(viewF)) != null) {
                    f.l(filterGroupE, pair);
                    break;
                }
                break;
            case 2:
                ((k) obj3).i((RecyclerView) obj2, (in.swiggy.android.feature.home.b) obj);
                break;
            default:
                boolean z = ((ObservableBoolean) obj3).b;
                a2 a2Var = ((RestaurantCardItem) obj2).b;
                a2Var.s.E0();
                if (z) {
                    a2Var.s.p2 = false;
                    if (((List) obj).size() > 1) {
                        a2Var.s.F0();
                    }
                }
                break;
        }
    }
}
