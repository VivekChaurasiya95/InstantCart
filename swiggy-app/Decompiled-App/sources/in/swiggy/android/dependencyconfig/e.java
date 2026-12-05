package in.swiggy.android.dependencyconfig;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41471a;
    public final /* synthetic */ AppCompatActivity b;

    public /* synthetic */ e(AppCompatActivity appCompatActivity, int i2) {
        this.f41471a = i2;
        this.b = appCompatActivity;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f41471a;
        AppCompatActivity appCompatActivity = this.b;
        String str = (String) obj;
        Bundle bundle = (Bundle) obj2;
        switch (i2) {
            case 0:
                str.getClass();
                bundle.getClass();
                if (bundle.getBoolean("menu_refresh_request")) {
                    appCompatActivity.setResult(-1);
                    appCompatActivity.finish();
                }
                break;
            default:
                str.getClass();
                bundle.getClass();
                if (bundle.getBoolean("menu_refresh_request")) {
                    appCompatActivity.setResult(-1);
                    appCompatActivity.finish();
                }
                break;
        }
        return Unit.f87273a;
    }
}
