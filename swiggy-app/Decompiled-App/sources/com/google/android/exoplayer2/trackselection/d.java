package com.google.android.exoplayer2.trackselection;

import android.content.SharedPreferences;
import com.google.android.exoplayer2.source.l1;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements k, OnCompleteListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f19245a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d(Object obj, boolean z) {
        this.b = obj;
        this.f19245a = z;
    }

    @Override // com.google.android.exoplayer2.trackselection.k
    public ImmutableList g(int i2, l1 l1Var, int[] iArr) {
        g gVar = (g) this.b;
        int i3 = ImmutableList.b;
        Object[] objArrCopyOf = new Object[4];
        int i4 = 0;
        int i5 = 0;
        while (i4 < l1Var.f18629a) {
            int i6 = i2;
            l1 l1Var2 = l1Var;
            e eVar = new e(i6, l1Var2, i4, gVar, iArr[i4], this.f19245a);
            int i7 = i5 + 1;
            if (objArrCopyOf.length < i7) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, in.swiggy.android.network.interceptors.v.l(objArrCopyOf.length, i7));
            }
            objArrCopyOf[i5] = eVar;
            i4++;
            i5 = i7;
            i2 = i6;
            l1Var = l1Var2;
        }
        return ImmutableList.i(i5, objArrCopyOf);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        SharedPreferences sharedPreferences = (SharedPreferences) this.b;
        task.getClass();
        sharedPreferences.getClass();
        if (this.f19245a) {
            sharedPreferences.edit().putLong("in_app_review_last_taken_track_page", System.currentTimeMillis()).apply();
        } else {
            sharedPreferences.edit().putLong("in_app_review_last_taken", System.currentTimeMillis()).apply();
        }
    }
}
