package in.swiggy.android.dish.customisation.viewmodels;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;

/* JADX INFO: loaded from: classes6.dex */
public final class n extends in.swiggy.android.viewutils.k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f43481e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.mvvm.aarch.a f43482f;

    public n(in.swiggy.android.feature.search.v vVar) {
        this.f43482f = vVar;
        this.f68532a = 101;
        this.b = 101;
        this.f68533c = 101;
        this.f68534d = 101;
    }

    @Override // in.swiggy.android.viewutils.k
    public void a(int i2) {
        int i3 = this.f43481e;
        in.swiggy.android.mvvm.aarch.a aVar = this.f43482f;
        switch (i3) {
            case 1:
                ObservableArrayList observableArrayList = ((in.swiggy.android.feature.search.v) aVar).P2;
                if (i2 > 0 && i2 < observableArrayList.size()) {
                    break;
                }
                break;
            case 2:
                in.swiggy.android.food.pageviewmodels.y yVar = (in.swiggy.android.food.pageviewmodels.y) aVar;
                if (yVar.P3.b) {
                    ObservableBoolean observableBoolean = yVar.N3;
                    if (i2 == 0) {
                        observableBoolean.f(false);
                    } else {
                        observableBoolean.f(true);
                    }
                }
                break;
        }
    }

    @Override // in.swiggy.android.viewutils.k
    public void b(int i2) {
        switch (this.f43481e) {
            case 3:
                in.swiggy.android.mvvm.viewmodels.account.i iVar = (in.swiggy.android.mvvm.viewmodels.account.i) this.f43482f;
                int i3 = iVar.F;
                if (i3 != -1) {
                    ObservableField observableField = iVar.C1;
                    if (i2 >= i3) {
                        observableField.f(8);
                    } else {
                        observableField.f(0);
                    }
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.viewutils.k
    public void c(int i2) {
        int i3 = this.f43481e;
        in.swiggy.android.mvvm.aarch.a aVar = this.f43482f;
        switch (i3) {
            case 0:
                p pVar = (p) aVar;
                if (i2 >= 0 && i2 < pVar.r.size()) {
                    pVar.x.f(i2);
                    m mVar = (m) pVar.r.get(i2);
                    m mVar2 = pVar.f43487h;
                    if (mVar2 != mVar) {
                        mVar2.f43478f.f(false);
                        mVar.f43478f.f(true);
                        pVar.f43487h = mVar;
                    }
                    break;
                }
                break;
            case 2:
                in.swiggy.android.food.pageviewmodels.y yVar = (in.swiggy.android.food.pageviewmodels.y) aVar;
                ObservableArrayList observableArrayList = yVar.t3;
                if (i2 >= 0 && i2 < observableArrayList.size() && (observableArrayList.get(i2) instanceof in.swiggy.android.discovery.viewmodels.e)) {
                    yVar.P4.f(8);
                    break;
                }
                break;
        }
    }

    @Override // in.swiggy.android.viewutils.k
    public void d(int i2) {
        switch (this.f43481e) {
            case 3:
                in.swiggy.android.mvvm.viewmodels.account.i iVar = (in.swiggy.android.mvvm.viewmodels.account.i) this.f43482f;
                int i3 = iVar.F;
                if (i3 != -1) {
                    ObservableField observableField = iVar.C1;
                    if (i2 <= i3) {
                        observableField.f(0);
                    } else {
                        observableField.f(8);
                    }
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.viewutils.k
    public void e(int i2) {
        switch (this.f43481e) {
            case 0:
                p pVar = (p) this.f43482f;
                int i3 = i2 + 1;
                if (i3 >= 0 && i3 < pVar.r.size()) {
                    pVar.x.f(i3);
                    m mVar = (m) pVar.r.get(i3);
                    m mVar2 = pVar.f43487h;
                    if (mVar2 != mVar) {
                        mVar2.f43478f.f(false);
                        mVar.f43478f.f(true);
                        pVar.f43487h = mVar;
                    }
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(in.swiggy.android.mvvm.viewmodels.account.i iVar) {
        super(102, 102, 102, 102);
        this.f43482f = iVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(p pVar) {
        super(101, 102, 101, 101);
        this.f43482f = pVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(in.swiggy.android.food.pageviewmodels.y yVar) {
        super(101, 101);
        this.f43482f = yVar;
    }
}
