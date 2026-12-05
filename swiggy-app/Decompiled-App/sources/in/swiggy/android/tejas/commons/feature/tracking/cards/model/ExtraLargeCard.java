package in.swiggy.android.tejas.commons.feature.tracking.cards.model;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001fB1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J3\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR&\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lin/swiggy/android/tejas/commons/feature/tracking/cards/model/ExtraLargeCard;", "Lin/swiggy/android/tejas/commons/feature/tracking/cards/model/ImageCard;", "subtitle", "", "backgroundColor", "subMessage", "", "Lin/swiggy/android/tejas/commons/feature/tracking/cards/model/ExtraLargeCard$ImageWithMessage;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getSubtitle", "()Ljava/lang/String;", "setSubtitle", "(Ljava/lang/String;)V", "getBackgroundColor", "setBackgroundColor", "getSubMessage", "()Ljava/util/List;", "setSubMessage", "(Ljava/util/List;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ImageWithMessage", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ExtraLargeCard extends ImageCard {

    @SerializedName("backgroundColor")
    private String backgroundColor;

    @SerializedName("bulletMessages")
    private List<ImageWithMessage> subMessage;

    @SerializedName("subtitle")
    private String subtitle;

    public /* synthetic */ ExtraLargeCard(String str, String str2, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExtraLargeCard copy$default(ExtraLargeCard extraLargeCard, String str, String str2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = extraLargeCard.subtitle;
        }
        if ((i2 & 2) != 0) {
            str2 = extraLargeCard.backgroundColor;
        }
        if ((i2 & 4) != 0) {
            list = extraLargeCard.subMessage;
        }
        return extraLargeCard.copy(str, str2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final List<ImageWithMessage> component3() {
        return this.subMessage;
    }

    @NotNull
    public final ExtraLargeCard copy(String subtitle, String backgroundColor, List<ImageWithMessage> subMessage) {
        return new ExtraLargeCard(subtitle, backgroundColor, subMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtraLargeCard)) {
            return false;
        }
        ExtraLargeCard extraLargeCard = (ExtraLargeCard) other;
        return Intrinsics.e(this.subtitle, extraLargeCard.subtitle) && Intrinsics.e(this.backgroundColor, extraLargeCard.backgroundColor) && Intrinsics.e(this.subMessage, extraLargeCard.subMessage);
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final List<ImageWithMessage> getSubMessage() {
        return this.subMessage;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public int hashCode() {
        String str = this.subtitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.backgroundColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<ImageWithMessage> list = this.subMessage;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final void setBackgroundColor(String str) {
        this.backgroundColor = str;
    }

    public final void setSubMessage(List<ImageWithMessage> list) {
        this.subMessage = list;
    }

    public final void setSubtitle(String str) {
        this.subtitle = str;
    }

    @NotNull
    public String toString() {
        String str = this.subtitle;
        String str2 = this.backgroundColor;
        return a1.m(w.w("ExtraLargeCard(subtitle=", str, ", backgroundColor=", str2, ", subMessage="), this.subMessage, ")");
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/tracking/cards/model/ExtraLargeCard$ImageWithMessage;", "", CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getImage", "()Ljava/lang/String;", "setImage", "(Ljava/lang/String;)V", "getText", "setText", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ImageWithMessage {

        @SerializedName("imageUrl")
        private String image;

        @SerializedName(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)
        private String text;

        public /* synthetic */ ImageWithMessage(String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2);
        }

        public static /* synthetic */ ImageWithMessage copy$default(ImageWithMessage imageWithMessage, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = imageWithMessage.image;
            }
            if ((i2 & 2) != 0) {
                str2 = imageWithMessage.text;
            }
            return imageWithMessage.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getImage() {
            return this.image;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @NotNull
        public final ImageWithMessage copy(String image, String text) {
            return new ImageWithMessage(image, text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ImageWithMessage)) {
                return false;
            }
            ImageWithMessage imageWithMessage = (ImageWithMessage) other;
            return Intrinsics.e(this.image, imageWithMessage.image) && Intrinsics.e(this.text, imageWithMessage.text);
        }

        public final String getImage() {
            return this.image;
        }

        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            String str = this.image;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.text;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public final void setImage(String str) {
            this.image = str;
        }

        public final void setText(String str) {
            this.text = str;
        }

        @NotNull
        public String toString() {
            return l.q("ImageWithMessage(image=", this.image, ", text=", this.text, ")");
        }

        public ImageWithMessage(String str, String str2) {
            this.image = str;
            this.text = str2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public ImageWithMessage() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }
    }

    public ExtraLargeCard(String str, String str2, List<ImageWithMessage> list) {
        super(null, 1, null);
        this.subtitle = str;
        this.backgroundColor = str2;
        this.subMessage = list;
    }

    public ExtraLargeCard() {
        this(null, null, null, 7, null);
    }
}
