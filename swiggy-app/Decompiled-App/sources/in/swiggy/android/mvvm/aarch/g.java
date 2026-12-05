package in.swiggy.android.mvvm.aarch;

import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.utils.l;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends MutableLiveData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedList f57519a = new LinkedList();

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void setValue(l lVar) {
        lVar.getClass();
        if (hasActiveObservers()) {
            super.setValue(lVar);
        } else {
            this.f57519a.add(lVar);
        }
    }

    @Override // androidx.lifecycle.LiveData
    public final void onActive() {
        LinkedList linkedList = this.f57519a;
        if (linkedList.isEmpty()) {
            super.onActive();
            return;
        }
        while (!linkedList.isEmpty()) {
            Object objPop = linkedList.pop();
            objPop.getClass();
            setValue((l) objPop);
        }
    }

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public final void postValue(Object obj) {
        l lVar = (l) obj;
        lVar.getClass();
        new Handler(Looper.getMainLooper()).post(new in.swiggy.android.imPdp.views.g(10, this, lVar));
    }
}
