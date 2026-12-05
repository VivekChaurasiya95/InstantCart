package in.swiggy.android.permission;

import android.content.Context;
import androidx.activity.result.contract.k;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Fragment f62158h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f62159i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.activity.result.b f62160j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Fragment fragment, List list) {
        super(list);
        fragment.getClass();
        list.getClass();
        this.f62158h = fragment;
        this.f62159i = list;
        androidx.activity.result.b bVarRegisterForActivityResult = fragment.registerForActivityResult(new k(0), new a(this.b, 1));
        bVarRegisterForActivityResult.getClass();
        this.f62160j = bVarRegisterForActivityResult;
    }

    @Override // in.swiggy.android.permission.d
    public final ArrayList b() {
        ArrayList arrayList = new ArrayList();
        for (String str : this.f62159i) {
            if (this.f62158h.shouldShowRequestPermissionRationale(str)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    @Override // in.swiggy.android.permission.d
    public final Context c() {
        return this.f62158h.getContext();
    }

    @Override // in.swiggy.android.permission.d
    public final androidx.activity.result.b f() {
        return this.f62160j;
    }
}
