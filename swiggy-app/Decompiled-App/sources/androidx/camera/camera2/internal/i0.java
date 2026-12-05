package androidx.camera.camera2.internal;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;

/* JADX INFO: loaded from: classes3.dex */
public final class i0 extends MediatorLiveData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LiveData f1108a;
    public final Object b;

    public i0(Object obj) {
        this.b = obj;
    }

    public final void a(MutableLiveData mutableLiveData) {
        LiveData liveData = this.f1108a;
        if (liveData != null) {
            super.removeSource(liveData);
        }
        this.f1108a = mutableLiveData;
        super.addSource(mutableLiveData, new Observer() { // from class: androidx.camera.camera2.internal.h0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f1094a.setValue(obj);
            }
        });
    }

    @Override // androidx.lifecycle.MediatorLiveData
    public final void addSource(LiveData liveData, Observer observer) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.lifecycle.LiveData
    public final Object getValue() {
        LiveData liveData = this.f1108a;
        return liveData == null ? this.b : liveData.getValue();
    }
}
