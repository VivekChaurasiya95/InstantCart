package in.swiggy.android.commonapp.databinding;

import android.os.Looper;
import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class p4 extends androidx.databinding.z {
    public static final SparseIntArray A;
    public final NormalButton w;
    public final NormalButton x;
    public in.swiggy.android.mvvm.viewmodels.address.c y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.primaryText, 3);
        sparseIntArray.put(in.swiggy.android.commonapp.h.secondaryText, 4);
        sparseIntArray.put(in.swiggy.android.commonapp.h.cl_bottons, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p4(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 6, null, A);
        NormalButton normalButton = (NormalButton) objArrX[2];
        NormalButton normalButton2 = (NormalButton) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.w = normalButton;
        this.x = normalButton2;
        this.z = -1L;
        normalButton.setTag(null);
        normalButton2.setTag(null);
        constraintLayout.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 != 0) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.z |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.y = (in.swiggy.android.mvvm.viewmodels.address.c) obj;
        synchronized (this) {
            this.z |= 2;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    /* JADX WARN: Code duplicated, block: B:26:0x005c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0068  */
    /* JADX WARN: Code duplicated, block: B:35:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        in.swiggy.android.dls.button.a aVar;
        Function0 function0;
        Function0 function1;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        final in.swiggy.android.mvvm.viewmodels.address.c cVar = this.y;
        long j3 = 7 & j2;
        if (j3 != 0) {
            ObservableField observableField = cVar != null ? cVar.f58036h : null;
            final int i2 = 0;
            R(0, observableField);
            aVar = observableField != null ? (in.swiggy.android.dls.button.a) observableField.e() : null;
            if ((j2 & 6) == 0 || cVar == null) {
                function0 = null;
            } else {
                final int i3 = 1;
                function0 = new Function0() { // from class: in.swiggy.android.mvvm.viewmodels.address.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i4 = i3;
                        c cVar2 = cVar;
                        switch (i4) {
                            case 0:
                                Function0 function2 = cVar2.f58033e;
                                if (function2 != null) {
                                    function2.invoke();
                                }
                                MutableLiveData mutableLiveData = cVar2.f58035g;
                                Boolean bool = Boolean.TRUE;
                                if (Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
                                    if (mutableLiveData != null) {
                                        mutableLiveData.setValue(bool);
                                    }
                                } else if (mutableLiveData != null) {
                                    mutableLiveData.postValue(bool);
                                }
                                break;
                            default:
                                Function0 function3 = cVar2.f58034f;
                                if (function3 != null) {
                                    function3.invoke();
                                }
                                MutableLiveData mutableLiveData2 = cVar2.f58035g;
                                Boolean bool2 = Boolean.TRUE;
                                if (Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
                                    if (mutableLiveData2 != null) {
                                        mutableLiveData2.setValue(bool2);
                                    }
                                } else if (mutableLiveData2 != null) {
                                    mutableLiveData2.postValue(bool2);
                                }
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                function1 = new Function0() { // from class: in.swiggy.android.mvvm.viewmodels.address.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i4 = i2;
                        c cVar2 = cVar;
                        switch (i4) {
                            case 0:
                                Function0 function2 = cVar2.f58033e;
                                if (function2 != null) {
                                    function2.invoke();
                                }
                                MutableLiveData mutableLiveData = cVar2.f58035g;
                                Boolean bool = Boolean.TRUE;
                                if (Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
                                    if (mutableLiveData != null) {
                                        mutableLiveData.setValue(bool);
                                    }
                                } else if (mutableLiveData != null) {
                                    mutableLiveData.postValue(bool);
                                }
                                break;
                            default:
                                Function0 function3 = cVar2.f58034f;
                                if (function3 != null) {
                                    function3.invoke();
                                }
                                MutableLiveData mutableLiveData2 = cVar2.f58035g;
                                Boolean bool2 = Boolean.TRUE;
                                if (Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
                                    if (mutableLiveData2 != null) {
                                        mutableLiveData2.setValue(bool2);
                                    }
                                } else if (mutableLiveData2 != null) {
                                    mutableLiveData2.postValue(bool2);
                                }
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            }
            if ((4 & j2) != 0) {
                this.w.setButtonType(ButtonType.Secondary);
                this.x.setButtonType(ButtonType.Primary);
            }
            if ((j2 & 6) != 0) {
                com.facebook.appevents.c.o0(this.w, function0);
                com.facebook.appevents.c.o0(this.x, function1);
            }
            if (j3 != 0) {
                in.swiggy.android.feature.home.bookinghud.f.R(this.w, aVar, null);
                in.swiggy.android.feature.home.bookinghud.f.R(this.x, aVar, null);
            }
        }
        aVar = null;
        function0 = null;
        function1 = function0;
        if ((4 & j2) != 0) {
            this.w.setButtonType(ButtonType.Secondary);
            this.x.setButtonType(ButtonType.Primary);
        }
        if ((j2 & 6) != 0) {
            com.facebook.appevents.c.o0(this.w, function0);
            com.facebook.appevents.c.o0(this.x, function1);
        }
        if (j3 != 0) {
            in.swiggy.android.feature.home.bookinghud.f.R(this.w, aVar, null);
            in.swiggy.android.feature.home.bookinghud.f.R(this.x, aVar, null);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.z = 4L;
        }
        C();
    }
}
