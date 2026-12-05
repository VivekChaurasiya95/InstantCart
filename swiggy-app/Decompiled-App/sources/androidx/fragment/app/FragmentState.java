package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.lifecycle.Lifecycle;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"BanParcelableUsage"})
final class FragmentState implements Parcelable {
    public static final Parcelable.Creator<FragmentState> CREATOR = new b(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10663a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f10664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f10665d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10666e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f10667f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f10668g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f10669h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f10670i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f10671j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f10672k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f10673l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f10674m;
    public final boolean n;

    public FragmentState(Parcel parcel) {
        this.f10663a = parcel.readString();
        this.b = parcel.readString();
        this.f10664c = parcel.readInt() != 0;
        this.f10665d = parcel.readInt();
        this.f10666e = parcel.readInt();
        this.f10667f = parcel.readString();
        this.f10668g = parcel.readInt() != 0;
        this.f10669h = parcel.readInt() != 0;
        this.f10670i = parcel.readInt() != 0;
        this.f10671j = parcel.readInt() != 0;
        this.f10672k = parcel.readInt();
        this.f10673l = parcel.readString();
        this.f10674m = parcel.readInt();
        this.n = parcel.readInt() != 0;
    }

    public final Fragment a(i0 i0Var, ClassLoader classLoader) {
        Fragment fragmentA = i0Var.a(this.f10663a);
        fragmentA.mWho = this.b;
        fragmentA.mFromLayout = this.f10664c;
        fragmentA.mRestored = true;
        fragmentA.mFragmentId = this.f10665d;
        fragmentA.mContainerId = this.f10666e;
        fragmentA.mTag = this.f10667f;
        fragmentA.mRetainInstance = this.f10668g;
        fragmentA.mRemoving = this.f10669h;
        fragmentA.mDetached = this.f10670i;
        fragmentA.mHidden = this.f10671j;
        fragmentA.mMaxState = Lifecycle.State.values()[this.f10672k];
        fragmentA.mTargetWho = this.f10673l;
        fragmentA.mTargetRequestCode = this.f10674m;
        fragmentA.mUserVisibleHint = this.n;
        return fragmentA;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f10663a);
        sb.append(" (");
        sb.append(this.b);
        sb.append(")}:");
        if (this.f10664c) {
            sb.append(" fromLayout");
        }
        int i2 = this.f10666e;
        if (i2 != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(i2));
        }
        String str = this.f10667f;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(str);
        }
        if (this.f10668g) {
            sb.append(" retainInstance");
        }
        if (this.f10669h) {
            sb.append(" removing");
        }
        if (this.f10670i) {
            sb.append(" detached");
        }
        if (this.f10671j) {
            sb.append(" hidden");
        }
        String str2 = this.f10673l;
        if (str2 != null) {
            sb.append(" targetWho=");
            sb.append(str2);
            sb.append(" targetRequestCode=");
            sb.append(this.f10674m);
        }
        if (this.n) {
            sb.append(" userVisibleHint");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f10663a);
        parcel.writeString(this.b);
        parcel.writeInt(this.f10664c ? 1 : 0);
        parcel.writeInt(this.f10665d);
        parcel.writeInt(this.f10666e);
        parcel.writeString(this.f10667f);
        parcel.writeInt(this.f10668g ? 1 : 0);
        parcel.writeInt(this.f10669h ? 1 : 0);
        parcel.writeInt(this.f10670i ? 1 : 0);
        parcel.writeInt(this.f10671j ? 1 : 0);
        parcel.writeInt(this.f10672k);
        parcel.writeString(this.f10673l);
        parcel.writeInt(this.f10674m);
        parcel.writeInt(this.n ? 1 : 0);
    }

    public FragmentState(Fragment fragment) {
        this.f10663a = fragment.getClass().getName();
        this.b = fragment.mWho;
        this.f10664c = fragment.mFromLayout;
        this.f10665d = fragment.mFragmentId;
        this.f10666e = fragment.mContainerId;
        this.f10667f = fragment.mTag;
        this.f10668g = fragment.mRetainInstance;
        this.f10669h = fragment.mRemoving;
        this.f10670i = fragment.mDetached;
        this.f10671j = fragment.mHidden;
        this.f10672k = fragment.mMaxState.ordinal();
        this.f10673l = fragment.mTargetWho;
        this.f10674m = fragment.mTargetRequestCode;
        this.n = fragment.mUserVisibleHint;
    }
}
