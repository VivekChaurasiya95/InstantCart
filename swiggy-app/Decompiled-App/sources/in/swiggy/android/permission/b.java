package in.swiggy.android.permission;

import android.content.Context;
import androidx.activity.result.contract.k;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AppCompatActivity f62148h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f62149i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.activity.result.b f62150j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AppCompatActivity appCompatActivity, List list) {
        super(list);
        appCompatActivity.getClass();
        list.getClass();
        this.f62148h = appCompatActivity;
        this.f62149i = list;
        int i2 = 0;
        androidx.activity.result.b bVarRegisterForActivityResult = appCompatActivity.registerForActivityResult(new k(i2), new a(this.b, i2));
        bVarRegisterForActivityResult.getClass();
        this.f62150j = bVarRegisterForActivityResult;
    }

    @Override // in.swiggy.android.permission.d
    public final ArrayList b() {
        ArrayList arrayList = new ArrayList();
        for (String str : this.f62149i) {
            if (this.f62148h.shouldShowRequestPermissionRationale(str)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    @Override // in.swiggy.android.permission.d
    public final Context c() {
        return this.f62148h;
    }

    @Override // in.swiggy.android.permission.d
    public final androidx.activity.result.b f() {
        return this.f62150j;
    }
}
