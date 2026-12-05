package in.swiggy.android.imshoppinglist.shoppingListV2.search.service;

import android.content.Context;
import androidx.activity.result.contract.k;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends in.swiggy.android.permission.d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.activity.result.b f53317h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ e f53318i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar, List list) {
        super(list);
        this.f53318i = eVar;
        this.f53317h = eVar.i().registerForActivityResult(new k(0), new d(this.b));
    }

    @Override // in.swiggy.android.permission.d
    public final ArrayList b() {
        ArrayList arrayList = new ArrayList();
        e eVar = this.f53318i;
        for (String str : eVar.f53329k) {
            if (eVar.i().shouldShowRequestPermissionRationale(str)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    @Override // in.swiggy.android.permission.d
    public final Context c() {
        return this.f53318i.i();
    }

    @Override // in.swiggy.android.permission.d
    public final androidx.activity.result.b f() {
        return this.f53317h;
    }
}
