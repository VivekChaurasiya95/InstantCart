package in.swiggy.android.tejas.commons.feature.referral.typeadapter;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import in.swiggy.android.tejas.commons.feature.referral.model.ContactSynWidget;
import in.swiggy.android.tejas.commons.feature.referral.model.ErrorContactSyncWidget;
import in.swiggy.android.tejas.commons.feature.referral.model.FaqContactSynWidget;
import in.swiggy.android.tejas.commons.feature.referral.model.InviteType1ContactSynWidget;
import in.swiggy.android.tejas.commons.feature.referral.model.InviteType2ContactSynWidget;
import in.swiggy.android.tejas.commons.feature.referral.model.InviteType3ContactSynWidget;
import in.swiggy.android.tejas.commons.feature.referral.model.MastheadContactSynWidget;
import in.swiggy.android.tejas.commons.feature.referral.model.MediaReferralData;
import in.swiggy.android.tejas.commons.feature.referral.model.ReferralCompactTracker;
import in.swiggy.android.tejas.commons.feature.referral.model.ReferralInfoText;
import in.swiggy.android.tejas.commons.feature.referral.model.ReferralPageConfigs;
import in.swiggy.android.tejas.commons.feature.referral.model.SwiggyMoneyContactSynWidget;
import in.swiggy.android.tejas.commons.feature.referral.model.TrackerContactSynWidget;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes.dex */
public final class a implements JsonDeserializer {
    @Override // com.google.gson.JsonDeserializer
    public final Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        jsonElement.getClass();
        String asString = jsonElement.getAsJsonObject().get("type").getAsString();
        if (asString == null) {
            return null;
        }
        switch (asString) {
            case "SWIGGY_MONEY":
                if (asString.equals(ContactSynWidget.SWIGGY_MONEY) && jsonDeserializationContext != null) {
                    return (ContactSynWidget) jsonDeserializationContext.deserialize(jsonElement, SwiggyMoneyContactSynWidget.class);
                }
            case "PAGE_CONFIGS":
                if (asString.equals(ContactSynWidget.PAGE_CONFIGS) && jsonDeserializationContext != null) {
                    return (ContactSynWidget) jsonDeserializationContext.deserialize(jsonElement, ReferralPageConfigs.class);
                }
            case "INVITE_TYPE_1":
                if (asString.equals(ContactSynWidget.INVITE_TYPE_1) && jsonDeserializationContext != null) {
                    return (ContactSynWidget) jsonDeserializationContext.deserialize(jsonElement, InviteType1ContactSynWidget.class);
                }
            case "INVITE_TYPE_2":
                if (asString.equals(ContactSynWidget.INVITE_TYPE_2) && jsonDeserializationContext != null) {
                    return (ContactSynWidget) jsonDeserializationContext.deserialize(jsonElement, InviteType2ContactSynWidget.class);
                }
            case "INVITE_TYPE_3":
                if (asString.equals(ContactSynWidget.INVITE_TYPE_3) && jsonDeserializationContext != null) {
                    return (ContactSynWidget) jsonDeserializationContext.deserialize(jsonElement, InviteType3ContactSynWidget.class);
                }
            case "TRACKER":
                if (asString.equals(ContactSynWidget.TRACKER) && jsonDeserializationContext != null) {
                    return (ContactSynWidget) jsonDeserializationContext.deserialize(jsonElement, TrackerContactSynWidget.class);
                }
            case "INFO_TEXT":
                if (asString.equals(ContactSynWidget.INFO_TEXT) && jsonDeserializationContext != null) {
                    return (ContactSynWidget) jsonDeserializationContext.deserialize(jsonElement, ReferralInfoText.class);
                }
            case "FAQ":
                if (asString.equals(ContactSynWidget.FAQ) && jsonDeserializationContext != null) {
                    return (ContactSynWidget) jsonDeserializationContext.deserialize(jsonElement, FaqContactSynWidget.class);
                }
            case "ERROR":
                if (asString.equals("ERROR") && jsonDeserializationContext != null) {
                    return (ContactSynWidget) jsonDeserializationContext.deserialize(jsonElement, ErrorContactSyncWidget.class);
                }
            case "MEDIA":
                if (asString.equals(ContactSynWidget.MEDIA) && jsonDeserializationContext != null) {
                    return (ContactSynWidget) jsonDeserializationContext.deserialize(jsonElement, MediaReferralData.class);
                }
            case "COMPACT_TRACKER":
                if (asString.equals(ContactSynWidget.COMPACT_TRACKER) && jsonDeserializationContext != null) {
                    return (ContactSynWidget) jsonDeserializationContext.deserialize(jsonElement, ReferralCompactTracker.class);
                }
            case "MASTHEAD":
                if (asString.equals(ContactSynWidget.MASTHEAD) && jsonDeserializationContext != null) {
                    return (ContactSynWidget) jsonDeserializationContext.deserialize(jsonElement, MastheadContactSynWidget.class);
                }
            default:
                return null;
        }
    }
}
