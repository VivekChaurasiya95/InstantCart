package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import in.swiggy.android.tejas.feature.superbutton.model.a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/NBAWidgetV2ActionData;", "", "<init>", "()V", "PrimaryButton", "ActionImage", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/NBAWidgetV2ActionData$ActionImage;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/NBAWidgetV2ActionData$PrimaryButton;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class NBAWidgetV2ActionData {

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/NBAWidgetV2ActionData$ActionImage;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/NBAWidgetV2ActionData;", "data", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/NBALiteMediaData;", "<init>", "(Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/NBALiteMediaData;)V", "getData", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/NBALiteMediaData;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ActionImage extends NBAWidgetV2ActionData {

        @NotNull
        private final NBALiteMediaData data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ActionImage(@NotNull NBALiteMediaData nBALiteMediaData) {
            super(null);
            nBALiteMediaData.getClass();
            this.data = nBALiteMediaData;
        }

        public static /* synthetic */ ActionImage copy$default(ActionImage actionImage, NBALiteMediaData nBALiteMediaData, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                nBALiteMediaData = actionImage.data;
            }
            return actionImage.copy(nBALiteMediaData);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final NBALiteMediaData getData() {
            return this.data;
        }

        @NotNull
        public final ActionImage copy(@NotNull NBALiteMediaData data) {
            data.getClass();
            return new ActionImage(data);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ActionImage) && Intrinsics.e(this.data, ((ActionImage) other).data);
        }

        @NotNull
        public final NBALiteMediaData getData() {
            return this.data;
        }

        public int hashCode() {
            return this.data.hashCode();
        }

        @NotNull
        public String toString() {
            return "ActionImage(data=" + this.data + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/NBAWidgetV2ActionData$PrimaryButton;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/NBAWidgetV2ActionData;", "Lin/swiggy/android/tejas/feature/superbutton/model/a;", "data", "<init>", "(Lin/swiggy/android/tejas/feature/superbutton/model/a;)V", "component1", "()Lin/swiggy/android/tejas/feature/superbutton/model/a;", "copy", "(Lin/swiggy/android/tejas/feature/superbutton/model/a;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/NBAWidgetV2ActionData$PrimaryButton;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lin/swiggy/android/tejas/feature/superbutton/model/a;", "getData", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PrimaryButton extends NBAWidgetV2ActionData {

        @NotNull
        private final a data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PrimaryButton(@NotNull a aVar) {
            super(null);
            aVar.getClass();
            this.data = aVar;
        }

        public static /* synthetic */ PrimaryButton copy$default(PrimaryButton primaryButton, a aVar, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                aVar = primaryButton.data;
            }
            return primaryButton.copy(aVar);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final a getData() {
            return this.data;
        }

        @NotNull
        public final PrimaryButton copy(@NotNull a data) {
            data.getClass();
            return new PrimaryButton(data);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PrimaryButton) && Intrinsics.e(this.data, ((PrimaryButton) other).data);
        }

        @NotNull
        public final a getData() {
            return this.data;
        }

        public int hashCode() {
            return this.data.hashCode();
        }

        @NotNull
        public String toString() {
            return "PrimaryButton(data=" + this.data + ")";
        }
    }

    public /* synthetic */ NBAWidgetV2ActionData(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private NBAWidgetV2ActionData() {
    }
}
