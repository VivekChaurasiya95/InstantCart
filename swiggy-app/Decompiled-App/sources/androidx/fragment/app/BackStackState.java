package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"BanParcelableUsage"})
class BackStackState implements Parcelable {
    public static final Parcelable.Creator<BackStackState> CREATOR = new b(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f10657a;
    public final ArrayList b;

    public BackStackState(Parcel parcel) {
        this.f10657a = parcel.createStringArrayList();
        this.b = parcel.createTypedArrayList(BackStackRecordState.CREATOR);
    }

    public final ArrayList a(FragmentManager fragmentManager, HashMap map) {
        ArrayList<String> arrayList = this.f10657a;
        HashMap map2 = new HashMap(arrayList.size());
        for (String str : arrayList) {
            Fragment fragment = (Fragment) map.get(str);
            if (fragment != null) {
                map2.put(fragment.mWho, fragment);
            } else {
                Bundle bundleI = fragmentManager.getFragmentStore().i(null, str);
                if (bundleI != null) {
                    ClassLoader classLoader = fragmentManager.getHost().b.getClassLoader();
                    Fragment fragmentA = ((FragmentState) bundleI.getParcelable("state")).a(fragmentManager.getFragmentFactory(), classLoader);
                    fragmentA.mSavedFragmentState = bundleI;
                    if (bundleI.getBundle("savedInstanceState") == null) {
                        fragmentA.mSavedFragmentState.putBundle("savedInstanceState", new Bundle());
                    }
                    Bundle bundle = bundleI.getBundle("arguments");
                    if (bundle != null) {
                        bundle.setClassLoader(classLoader);
                    }
                    fragmentA.setArguments(bundle);
                    map2.put(fragmentA.mWho, fragmentA);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (BackStackRecordState backStackRecordState : this.b) {
            ArrayList arrayList3 = backStackRecordState.b;
            a aVar = new a(fragmentManager);
            backStackRecordState.a(aVar);
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                String str2 = (String) arrayList3.get(i2);
                if (str2 != null) {
                    Fragment fragment2 = (Fragment) map2.get(str2);
                    if (fragment2 == null) {
                        defpackage.e.f(androidx.camera.camera2.internal.l.w(new StringBuilder("Restoring FragmentTransaction "), backStackRecordState.f10649f, " failed due to missing saved state for Fragment (", str2, ")"));
                        return null;
                    }
                    ((p1) aVar.f10770a.get(i2)).b = fragment2;
                }
            }
            arrayList2.add(aVar);
        }
        return arrayList2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeStringList(this.f10657a);
        parcel.writeTypedList(this.b);
    }

    public BackStackState(ArrayList arrayList, ArrayList arrayList2) {
        this.f10657a = arrayList;
        this.b = arrayList2;
    }
}
