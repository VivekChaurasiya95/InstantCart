package in.swiggy.android.commonsui.extensions;

import androidx.databinding.ObservableField;
import in.swiggy.android.commons.utils.n;
import io.reactivex.e;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32260a;
    public final /* synthetic */ ObservableField b;

    public /* synthetic */ b(ObservableField observableField, int i2) {
        this.f32260a = i2;
        this.b = observableField;
    }

    public final void a(e eVar) {
        int i2 = this.f32260a;
        ObservableField observableField = this.b;
        switch (i2) {
            case 0:
                Object obj = observableField.b;
                if (obj != null) {
                    eVar.onNext(obj);
                }
                d dVar = new d(observableField, eVar);
                observableField.z(dVar);
                eVar.b(io.reactivex.disposables.c.b(new n(observableField, dVar, 1)));
                break;
            default:
                if (observableField.e() != null) {
                    eVar.onNext(observableField.e());
                }
                d dVar2 = new d(eVar, observableField);
                observableField.z(dVar2);
                eVar.b(io.reactivex.disposables.c.b(new n(observableField, dVar2, 2)));
                break;
        }
    }
}
