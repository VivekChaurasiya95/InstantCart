package com.newrelic.agent.android.sessionReplay.capture;

import com.newrelic.agent.android.sessionReplay.internal.NewRelicIdGenerator;
import com.newrelic.agent.android.sessionReplay.models.Data;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.InputCapable;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.MutationRecord;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebIncrementalEvent;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebInputData;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebMutationData;
import com.newrelic.agent.android.sessionReplay.models.InitialOffset;
import com.newrelic.agent.android.sessionReplay.models.Node;
import com.newrelic.agent.android.sessionReplay.models.RRWebElementNode;
import com.newrelic.agent.android.sessionReplay.models.RRWebEvent;
import com.newrelic.agent.android.sessionReplay.models.RRWebFullSnapshotEvent;
import com.newrelic.agent.android.sessionReplay.models.RRWebMetaEvent;
import com.newrelic.agent.android.sessionReplay.models.RRWebNode;
import com.newrelic.agent.android.sessionReplay.models.RRWebTextNode;
import com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class SessionReplayProcessor {
    public static int RRWEB_TYPE_FULL_SNAPSHOT = 2;
    public static int RRWEB_TYPE_INCREMENTAL_SNAPSHOT = 3;
    private SessionReplayFrame lastFrame;

    private void addFullFrameSnapshot(ArrayList<RRWebEvent> arrayList, SessionReplayFrame sessionReplayFrame) {
        arrayList.add(createMetaEvent(sessionReplayFrame));
        arrayList.add(processFullFrame(sessionReplayFrame));
    }

    private List<SessionReplayViewThingyInterface> flattenTree(SessionReplayViewThingyInterface sessionReplayViewThingyInterface) {
        ArrayList arrayList = new ArrayList();
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(sessionReplayViewThingyInterface);
        while (!arrayDeque.isEmpty()) {
            SessionReplayViewThingyInterface sessionReplayViewThingyInterface2 = (SessionReplayViewThingyInterface) arrayDeque.pop();
            arrayList.add(sessionReplayViewThingyInterface2);
            List<? extends SessionReplayViewThingyInterface> subviews = sessionReplayViewThingyInterface2.getSubviews();
            for (int size = subviews.size() - 1; size >= 0; size--) {
                arrayDeque.push(subviews.get(size));
            }
        }
        return arrayList;
    }

    private List<RRWebIncrementalEvent> processIncrementalFrame(SessionReplayFrame sessionReplayFrame, SessionReplayFrame sessionReplayFrame2) {
        RRWebInputData rRWebInputDataGenerateInputData;
        List<SessionReplayViewThingyInterface> listFlattenTree = flattenTree(sessionReplayFrame.rootThingy);
        ExperimentalDiffGenerator.DiffResult diffResultFindAddedAndRemovedItems = ExperimentalDiffGenerator.findAddedAndRemovedItems(listFlattenTree, flattenTree(sessionReplayFrame2.rootThingy));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        for (SessionReplayViewThingyInterface sessionReplayViewThingyInterface : diffResultFindAddedAndRemovedItems.getAddedItems()) {
            arrayList.addAll(sessionReplayViewThingyInterface.generateAdditionNodes(sessionReplayViewThingyInterface.getParentViewId()));
        }
        for (SessionReplayViewThingyInterface sessionReplayViewThingyInterface2 : diffResultFindAddedAndRemovedItems.getRemovedItems()) {
            arrayList2.add(new RRWebMutationData.RemoveRecord(sessionReplayViewThingyInterface2.getParentViewId(), sessionReplayViewThingyInterface2.getViewId()));
        }
        HashMap map = new HashMap();
        for (SessionReplayViewThingyInterface sessionReplayViewThingyInterface3 : listFlattenTree) {
            map.put(Integer.valueOf(sessionReplayViewThingyInterface3.getViewId()), sessionReplayViewThingyInterface3);
        }
        for (SessionReplayViewThingyInterface sessionReplayViewThingyInterface4 : diffResultFindAddedAndRemovedItems.getUpdatedItems()) {
            SessionReplayViewThingyInterface sessionReplayViewThingyInterface5 = (SessionReplayViewThingyInterface) map.get(Integer.valueOf(sessionReplayViewThingyInterface4.getViewId()));
            if (sessionReplayViewThingyInterface5 != null) {
                for (MutationRecord mutationRecord : sessionReplayViewThingyInterface5.generateDifferences(sessionReplayViewThingyInterface4)) {
                    if (mutationRecord instanceof RRWebMutationData.TextRecord) {
                        arrayList3.add((RRWebMutationData.TextRecord) mutationRecord);
                    } else if (mutationRecord instanceof RRWebMutationData.AttributeRecord) {
                        arrayList4.add((RRWebMutationData.AttributeRecord) mutationRecord);
                    }
                }
                if ((sessionReplayViewThingyInterface5 instanceof InputCapable) && (rRWebInputDataGenerateInputData = ((InputCapable) sessionReplayViewThingyInterface5).generateInputData(sessionReplayViewThingyInterface4)) != null) {
                    arrayList5.add(rRWebInputDataGenerateInputData);
                }
            }
        }
        RRWebMutationData rRWebMutationData = new RRWebMutationData();
        rRWebMutationData.adds = arrayList;
        rRWebMutationData.removes = arrayList2;
        rRWebMutationData.texts = arrayList3;
        rRWebMutationData.attributes = arrayList4;
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(new RRWebIncrementalEvent(sessionReplayFrame2.timestamp, rRWebMutationData));
        Iterator it = arrayList5.iterator();
        while (it.hasNext()) {
            arrayList6.add(new RRWebIncrementalEvent(sessionReplayFrame2.timestamp, (RRWebInputData) it.next()));
        }
        return arrayList6;
    }

    private RRWebNode recursivelyProcessThingy(SessionReplayViewThingyInterface sessionReplayViewThingyInterface, StringBuilder sb) {
        sb.append(sessionReplayViewThingyInterface.generateCssDescription());
        sb.append(" }");
        ArrayList arrayList = new ArrayList();
        RRWebElementNode rRWebElementNodeGenerateRRWebNode = sessionReplayViewThingyInterface.generateRRWebNode();
        Iterator<? extends SessionReplayViewThingyInterface> it = sessionReplayViewThingyInterface.getSubviews().iterator();
        while (it.hasNext()) {
            arrayList.add(recursivelyProcessThingy(it.next(), sb));
        }
        rRWebElementNodeGenerateRRWebNode.childNodes.addAll(arrayList);
        return rRWebElementNodeGenerateRRWebNode;
    }

    public RRWebMetaEvent createMetaEvent(SessionReplayFrame sessionReplayFrame) {
        return new RRWebMetaEvent(new RRWebMetaEvent.RRWebMetaEventData("https://newrelic.com", sessionReplayFrame.width, sessionReplayFrame.height), sessionReplayFrame.timestamp);
    }

    public void onNewScreen() {
        this.lastFrame = null;
    }

    public List<RRWebEvent> processFrames(List<SessionReplayFrame> list, boolean z) {
        ArrayList<RRWebEvent> arrayList = new ArrayList<>();
        for (SessionReplayFrame sessionReplayFrame : list) {
            if (z || this.lastFrame == null) {
                addFullFrameSnapshot(arrayList, sessionReplayFrame);
            } else if (sessionReplayFrame.rootThingy.getViewId() == this.lastFrame.rootThingy.getViewId()) {
                arrayList.addAll(processIncrementalFrame(this.lastFrame, sessionReplayFrame));
            } else {
                int i2 = sessionReplayFrame.width;
                SessionReplayFrame sessionReplayFrame2 = this.lastFrame;
                if (i2 == sessionReplayFrame2.width && sessionReplayFrame.height == sessionReplayFrame2.height) {
                    addFullFrameSnapshot(arrayList, sessionReplayFrame);
                } else {
                    addFullFrameSnapshot(arrayList, sessionReplayFrame);
                }
            }
            this.lastFrame = sessionReplayFrame;
        }
        return arrayList;
    }

    public RRWebFullSnapshotEvent processFullFrame(SessionReplayFrame sessionReplayFrame) {
        StringBuilder sb = new StringBuilder();
        RRWebNode rRWebNodeRecursivelyProcessThingy = recursivelyProcessThingy(sessionReplayFrame.rootThingy, sb);
        return new RRWebFullSnapshotEvent(sessionReplayFrame.timestamp, new Data(new InitialOffset(0, 0), new Node(0, NewRelicIdGenerator.generateId(), Collections.singletonList(new RRWebElementNode(null, RRWebElementNode.TAG_TYPE_HTML, NewRelicIdGenerator.generateId(), new ArrayList(Arrays.asList(new RRWebElementNode(null, RRWebElementNode.TAG_TYPE_HEAD, NewRelicIdGenerator.generateId(), new ArrayList(Collections.singletonList(new RRWebElementNode(null, RRWebElementNode.TAG_TYPE_STYLE, NewRelicIdGenerator.generateId(), new ArrayList(Collections.singletonList(new RRWebTextNode(sb.toString(), Boolean.TRUE, NewRelicIdGenerator.generateId()))))))), new RRWebElementNode(null, RRWebElementNode.TAG_TYPE_BODY, NewRelicIdGenerator.generateId(), new ArrayList(Collections.singletonList(rRWebNodeRecursivelyProcessThingy))))))))));
    }
}
