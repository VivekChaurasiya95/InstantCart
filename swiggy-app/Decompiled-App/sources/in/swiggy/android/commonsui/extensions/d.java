package in.swiggy.android.commonsui.extensions;

import androidx.databinding.ObservableField;
import androidx.databinding.m;
import androidx.databinding.n;
import io.reactivex.e;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32262a = 0;
    public final /* synthetic */ e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ObservableField f32263c;

    public d(ObservableField observableField, e eVar) {
        this.f32263c = observableField;
        this.b = eVar;
    }

    @Override // androidx.databinding.m
    public final void d(int i2, n nVar) {
        int i3 = this.f32262a;
        ObservableField observableField = this.f32263c;
        e eVar = this.b;
        switch (i3) {
            case 0:
                nVar.getClass();
                Object obj = observableField.b;
                if (obj != null) {
                    eVar.onNext(obj);
                }
                break;
            default:
                eVar.onNext(observableField.e());
                break;
        }
    }

    public d(e eVar, ObservableField observableField) {
        this.b = eVar;
        this.f32263c = observableField;
    }
}
