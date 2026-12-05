package com.facebook;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/facebook/FacebookRequestError;", "Landroid/os/Parcelable;", "Category", "com/moengage/firebase/a", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FacebookRequestError implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15910a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f15912d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f15913e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f15914f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f15915g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f15916h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final FacebookException f15917i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final com.moengage.firebase.a f15909j = new com.moengage.firebase.a(18);

    @NotNull
    public static final Parcelable.Creator<FacebookRequestError> CREATOR = new androidx.databinding.o(9);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/facebook/FacebookRequestError$Category;", "", "(Ljava/lang/String;I)V", "LOGIN_RECOVERABLE", in.swiggy.android.tejas.feature.home.model.k.OTHER, "TRANSIENT", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public enum Category {
        LOGIN_RECOVERABLE,
        OTHER,
        TRANSIENT
    }

    public FacebookRequestError(int i2, int i3, int i4, String str, String str2, String str3, String str4, Object obj, FacebookException facebookException, boolean z) {
        Set set;
        Set set2;
        Set set3;
        Category category;
        this.f15910a = i2;
        this.b = i3;
        this.f15911c = i4;
        this.f15912d = str;
        this.f15913e = str3;
        this.f15914f = str4;
        this.f15915g = obj;
        this.f15916h = str2;
        com.moengage.firebase.a aVar = f15909j;
        if (facebookException != null) {
            this.f15917i = facebookException;
            category = Category.OTHER;
        } else {
            this.f15917i = new FacebookServiceException(this, a());
            com.facebook.internal.e eVarK = aVar.k();
            Map map = eVarK.b;
            Map map2 = eVarK.f16276c;
            Map map3 = eVarK.f16275a;
            category = z ? Category.TRANSIENT : (map3 != null && map3.containsKey(Integer.valueOf(i3)) && ((set3 = (Set) map3.get(Integer.valueOf(i3))) == null || set3.contains(Integer.valueOf(i4)))) ? Category.OTHER : (map2 != null && map2.containsKey(Integer.valueOf(i3)) && ((set2 = (Set) map2.get(Integer.valueOf(i3))) == null || set2.contains(Integer.valueOf(i4)))) ? Category.LOGIN_RECOVERABLE : (map != null && map.containsKey(Integer.valueOf(i3)) && ((set = (Set) map.get(Integer.valueOf(i3))) == null || set.contains(Integer.valueOf(i4)))) ? Category.TRANSIENT : Category.OTHER;
        }
        aVar.k();
        if (category == null) {
            return;
        }
        int i5 = com.facebook.internal.d.f16272a[category.ordinal()];
    }

    public final String a() {
        String str = this.f15916h;
        if (str != null) {
            return str;
        }
        FacebookException facebookException = this.f15917i;
        if (facebookException != null) {
            return facebookException.getLocalizedMessage();
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "{HttpStatus: " + this.f15910a + ", errorCode: " + this.b + ", subErrorCode: " + this.f15911c + ", errorType: " + this.f15912d + ", errorMessage: " + a() + "}";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeInt(this.f15910a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.f15911c);
        parcel.writeString(this.f15912d);
        parcel.writeString(a());
        parcel.writeString(this.f15913e);
        parcel.writeString(this.f15914f);
    }

    public FacebookRequestError(Exception exc) {
        this(-1, -1, -1, null, null, null, null, null, exc instanceof FacebookException ? (FacebookException) exc : new FacebookException(exc), false);
    }
}
