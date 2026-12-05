package in.swiggy.android.mvvm.viewmodels.account;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;

/* JADX INFO: loaded from: classes6.dex */
public final class l extends in.swiggy.android.base.h {
    public final ObservableField A;
    public final in.swiggy.android.mvvm.services.a B;
    public final in.swiggy.android.tejas.feature.chathead.models.c v;
    public final ObservableField w;
    public final ObservableBoolean x;
    public final ObservableField y;
    public final ObservableBoolean z;

    public l(in.swiggy.android.tejas.feature.chathead.models.c cVar, in.swiggy.android.mvvm.services.a aVar) {
        cVar.getClass();
        this.v = cVar;
        this.w = new ObservableField();
        this.x = new ObservableBoolean();
        this.y = new ObservableField();
        this.z = new ObservableBoolean(false);
        this.A = new ObservableField();
        this.B = aVar;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        boolean zBooleanValue;
        in.swiggy.android.tejas.feature.chathead.models.c cVar = this.v;
        this.w.f(cVar.getText());
        this.x.f(true);
        Integer numValueOf = Integer.valueOf(in.swiggy.android.commonapp.n.TextBold14spReadChat);
        ObservableField observableField = this.A;
        observableField.f(numValueOf);
        Boolean read = cVar.getRead();
        if (read != null && !(zBooleanValue = read.booleanValue())) {
            this.z.f(!zBooleanValue);
            observableField.f(Integer.valueOf(in.swiggy.android.commonapp.n.TextBold14spUnreadChat));
        }
        this.y.f(cVar.getAvatarUrl());
    }
}
