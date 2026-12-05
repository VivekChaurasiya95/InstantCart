package in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.home.model.dynamicinfov2.StaggeredRefreshInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/EndAction;", "Landroid/os/Parcelable;", "<init>", "()V", "Navigation", "PopUp", "RemoveWidget", "ScreenRefresh", "None", "StaggeredScreenRefresh", "StaggeredWidgetRefresh", "CardRefresh", "Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/EndAction$CardRefresh;", "Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/EndAction$Navigation;", "Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/EndAction$None;", "Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/EndAction$PopUp;", "Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/EndAction$RemoveWidget;", "Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/EndAction$ScreenRefresh;", "Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/EndAction$StaggeredScreenRefresh;", "Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/EndAction$StaggeredWidgetRefresh;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class EndAction implements Parcelable {

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/EndAction$CardRefresh;", "Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/EndAction;", "cardRefreshInfo", "Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/CardRefreshInfo;", "<init>", "(Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/CardRefreshInfo;)V", "getCardRefreshInfo", "()Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/CardRefreshInfo;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class CardRefresh extends EndAction {

        @NotNull
        public static final Parcelable.Creator<CardRefresh> CREATOR = new Creator();

        @NotNull
        private final CardRefreshInfo cardRefreshInfo;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Creator implements Parcelable.Creator<CardRefresh> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final CardRefresh createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new CardRefresh(CardRefreshInfo.CREATOR.createFromParcel(parcel));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final CardRefresh[] newArray(int i2) {
                return new CardRefresh[i2];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CardRefresh(@NotNull CardRefreshInfo cardRefreshInfo) {
            super(null);
            cardRefreshInfo.getClass();
            this.cardRefreshInfo = cardRefreshInfo;
        }

        public static /* synthetic */ CardRefresh copy$default(CardRefresh cardRefresh, CardRefreshInfo cardRefreshInfo, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                cardRefreshInfo = cardRefresh.cardRefreshInfo;
            }
            return cardRefresh.copy(cardRefreshInfo);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CardRefreshInfo getCardRefreshInfo() {
            return this.cardRefreshInfo;
        }

        @NotNull
        public final CardRefresh copy(@NotNull CardRefreshInfo cardRefreshInfo) {
            cardRefreshInfo.getClass();
            return new CardRefresh(cardRefreshInfo);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CardRefresh) && Intrinsics.e(this.cardRefreshInfo, ((CardRefresh) other).cardRefreshInfo);
        }

        @NotNull
        public final CardRefreshInfo getCardRefreshInfo() {
            return this.cardRefreshInfo;
        }

        public int hashCode() {
            return this.cardRefreshInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "CardRefresh(cardRefreshInfo=" + this.cardRefreshInfo + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            dest.getClass();
            this.cardRefreshInfo.writeToParcel(dest, flags);
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/EndAction$Navigation;", "Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/EndAction;", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "<init>", "(Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;)V", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Navigation extends EndAction {

        @NotNull
        public static final Parcelable.Creator<Navigation> CREATOR = new Creator();

        @NotNull
        private final CTA cta;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Creator implements Parcelable.Creator<Navigation> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Navigation createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new Navigation(CTA.CREATOR.createFromParcel(parcel));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Navigation[] newArray(int i2) {
                return new Navigation[i2];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Navigation(@NotNull CTA cta) {
            super(null);
            cta.getClass();
            this.cta = cta;
        }

        public static /* synthetic */ Navigation copy$default(Navigation navigation, CTA cta, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                cta = navigation.cta;
            }
            return navigation.copy(cta);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CTA getCta() {
            return this.cta;
        }

        @NotNull
        public final Navigation copy(@NotNull CTA cta) {
            cta.getClass();
            return new Navigation(cta);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Navigation) && Intrinsics.e(this.cta, ((Navigation) other).cta);
        }

        @NotNull
        public final CTA getCta() {
            return this.cta;
        }

        public int hashCode() {
            return this.cta.hashCode();
        }

        @NotNull
        public String toString() {
            return "Navigation(cta=" + this.cta + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            dest.getClass();
            this.cta.writeToParcel(dest, flags);
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/EndAction$None;", "Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/EndAction;", "<init>", "()V", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class None extends EndAction {

        @NotNull
        public static final None INSTANCE = new None();

        @NotNull
        public static final Parcelable.Creator<None> CREATOR = new Creator();

        @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Creator implements Parcelable.Creator<None> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final None createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return None.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final None[] newArray(int i2) {
                return new None[i2];
            }
        }

        private None() {
            super(null);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof None);
        }

        public int hashCode() {
            return -1261924387;
        }

        @NotNull
        public String toString() {
            return "None";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            dest.getClass();
            dest.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/EndAction$PopUp;", "Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/EndAction;", "popInfo", "Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/PopupInfo;", "<init>", "(Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/PopupInfo;)V", "getPopInfo", "()Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/PopupInfo;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PopUp extends EndAction {

        @NotNull
        public static final Parcelable.Creator<PopUp> CREATOR = new Creator();

        @NotNull
        private final PopupInfo popInfo;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Creator implements Parcelable.Creator<PopUp> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PopUp createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new PopUp(PopupInfo.CREATOR.createFromParcel(parcel));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PopUp[] newArray(int i2) {
                return new PopUp[i2];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PopUp(@NotNull PopupInfo popupInfo) {
            super(null);
            popupInfo.getClass();
            this.popInfo = popupInfo;
        }

        public static /* synthetic */ PopUp copy$default(PopUp popUp, PopupInfo popupInfo, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                popupInfo = popUp.popInfo;
            }
            return popUp.copy(popupInfo);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PopupInfo getPopInfo() {
            return this.popInfo;
        }

        @NotNull
        public final PopUp copy(@NotNull PopupInfo popInfo) {
            popInfo.getClass();
            return new PopUp(popInfo);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PopUp) && Intrinsics.e(this.popInfo, ((PopUp) other).popInfo);
        }

        @NotNull
        public final PopupInfo getPopInfo() {
            return this.popInfo;
        }

        public int hashCode() {
            return this.popInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "PopUp(popInfo=" + this.popInfo + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            dest.getClass();
            this.popInfo.writeToParcel(dest, flags);
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/EndAction$RemoveWidget;", "Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/EndAction;", "<init>", "()V", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class RemoveWidget extends EndAction {

        @NotNull
        public static final RemoveWidget INSTANCE = new RemoveWidget();

        @NotNull
        public static final Parcelable.Creator<RemoveWidget> CREATOR = new Creator();

        @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Creator implements Parcelable.Creator<RemoveWidget> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RemoveWidget createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return RemoveWidget.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RemoveWidget[] newArray(int i2) {
                return new RemoveWidget[i2];
            }
        }

        private RemoveWidget() {
            super(null);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof RemoveWidget);
        }

        public int hashCode() {
            return 623130509;
        }

        @NotNull
        public String toString() {
            return "RemoveWidget";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            dest.getClass();
            dest.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/EndAction$ScreenRefresh;", "Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/EndAction;", "<init>", "()V", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ScreenRefresh extends EndAction {

        @NotNull
        public static final ScreenRefresh INSTANCE = new ScreenRefresh();

        @NotNull
        public static final Parcelable.Creator<ScreenRefresh> CREATOR = new Creator();

        @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Creator implements Parcelable.Creator<ScreenRefresh> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ScreenRefresh createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return ScreenRefresh.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ScreenRefresh[] newArray(int i2) {
                return new ScreenRefresh[i2];
            }
        }

        private ScreenRefresh() {
            super(null);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ScreenRefresh);
        }

        public int hashCode() {
            return 2068406730;
        }

        @NotNull
        public String toString() {
            return "ScreenRefresh";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            dest.getClass();
            dest.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/EndAction$StaggeredScreenRefresh;", "Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/EndAction;", "staggeredRefreshInfo", "Lin/swiggy/android/tejas/feature/home/model/dynamicinfov2/StaggeredRefreshInfo;", "<init>", "(Lin/swiggy/android/tejas/feature/home/model/dynamicinfov2/StaggeredRefreshInfo;)V", "getStaggeredRefreshInfo", "()Lin/swiggy/android/tejas/feature/home/model/dynamicinfov2/StaggeredRefreshInfo;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class StaggeredScreenRefresh extends EndAction {

        @NotNull
        public static final Parcelable.Creator<StaggeredScreenRefresh> CREATOR = new Creator();

        @NotNull
        private final StaggeredRefreshInfo staggeredRefreshInfo;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Creator implements Parcelable.Creator<StaggeredScreenRefresh> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final StaggeredScreenRefresh createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new StaggeredScreenRefresh(StaggeredRefreshInfo.CREATOR.createFromParcel(parcel));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final StaggeredScreenRefresh[] newArray(int i2) {
                return new StaggeredScreenRefresh[i2];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StaggeredScreenRefresh(@NotNull StaggeredRefreshInfo staggeredRefreshInfo) {
            super(null);
            staggeredRefreshInfo.getClass();
            this.staggeredRefreshInfo = staggeredRefreshInfo;
        }

        public static /* synthetic */ StaggeredScreenRefresh copy$default(StaggeredScreenRefresh staggeredScreenRefresh, StaggeredRefreshInfo staggeredRefreshInfo, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                staggeredRefreshInfo = staggeredScreenRefresh.staggeredRefreshInfo;
            }
            return staggeredScreenRefresh.copy(staggeredRefreshInfo);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StaggeredRefreshInfo getStaggeredRefreshInfo() {
            return this.staggeredRefreshInfo;
        }

        @NotNull
        public final StaggeredScreenRefresh copy(@NotNull StaggeredRefreshInfo staggeredRefreshInfo) {
            staggeredRefreshInfo.getClass();
            return new StaggeredScreenRefresh(staggeredRefreshInfo);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StaggeredScreenRefresh) && Intrinsics.e(this.staggeredRefreshInfo, ((StaggeredScreenRefresh) other).staggeredRefreshInfo);
        }

        @NotNull
        public final StaggeredRefreshInfo getStaggeredRefreshInfo() {
            return this.staggeredRefreshInfo;
        }

        public int hashCode() {
            return this.staggeredRefreshInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "StaggeredScreenRefresh(staggeredRefreshInfo=" + this.staggeredRefreshInfo + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            dest.getClass();
            this.staggeredRefreshInfo.writeToParcel(dest, flags);
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/EndAction$StaggeredWidgetRefresh;", "Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/EndAction;", "staggeredRefreshInfo", "Lin/swiggy/android/tejas/feature/home/model/dynamicinfov2/StaggeredRefreshInfo;", "<init>", "(Lin/swiggy/android/tejas/feature/home/model/dynamicinfov2/StaggeredRefreshInfo;)V", "getStaggeredRefreshInfo", "()Lin/swiggy/android/tejas/feature/home/model/dynamicinfov2/StaggeredRefreshInfo;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class StaggeredWidgetRefresh extends EndAction {

        @NotNull
        public static final Parcelable.Creator<StaggeredWidgetRefresh> CREATOR = new Creator();

        @NotNull
        private final StaggeredRefreshInfo staggeredRefreshInfo;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Creator implements Parcelable.Creator<StaggeredWidgetRefresh> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final StaggeredWidgetRefresh createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new StaggeredWidgetRefresh(StaggeredRefreshInfo.CREATOR.createFromParcel(parcel));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final StaggeredWidgetRefresh[] newArray(int i2) {
                return new StaggeredWidgetRefresh[i2];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StaggeredWidgetRefresh(@NotNull StaggeredRefreshInfo staggeredRefreshInfo) {
            super(null);
            staggeredRefreshInfo.getClass();
            this.staggeredRefreshInfo = staggeredRefreshInfo;
        }

        public static /* synthetic */ StaggeredWidgetRefresh copy$default(StaggeredWidgetRefresh staggeredWidgetRefresh, StaggeredRefreshInfo staggeredRefreshInfo, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                staggeredRefreshInfo = staggeredWidgetRefresh.staggeredRefreshInfo;
            }
            return staggeredWidgetRefresh.copy(staggeredRefreshInfo);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StaggeredRefreshInfo getStaggeredRefreshInfo() {
            return this.staggeredRefreshInfo;
        }

        @NotNull
        public final StaggeredWidgetRefresh copy(@NotNull StaggeredRefreshInfo staggeredRefreshInfo) {
            staggeredRefreshInfo.getClass();
            return new StaggeredWidgetRefresh(staggeredRefreshInfo);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StaggeredWidgetRefresh) && Intrinsics.e(this.staggeredRefreshInfo, ((StaggeredWidgetRefresh) other).staggeredRefreshInfo);
        }

        @NotNull
        public final StaggeredRefreshInfo getStaggeredRefreshInfo() {
            return this.staggeredRefreshInfo;
        }

        public int hashCode() {
            return this.staggeredRefreshInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "StaggeredWidgetRefresh(staggeredRefreshInfo=" + this.staggeredRefreshInfo + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            dest.getClass();
            this.staggeredRefreshInfo.writeToParcel(dest, flags);
        }
    }

    public /* synthetic */ EndAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private EndAction() {
    }
}
