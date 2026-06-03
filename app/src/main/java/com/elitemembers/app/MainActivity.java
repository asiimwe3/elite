package com.elitemembers.app;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.util.LinkedHashMap;
import java.util.Map;

public class MainActivity extends Activity {
    private final int midnight = Color.rgb(13, 16, 32);
    private final int panel = Color.rgb(24, 28, 51);
    private final int gold = Color.rgb(245, 158, 11);
    private final int goldSoft = Color.rgb(255, 209, 102);
    private final int text = Color.rgb(248, 250, 252);
    private final int muted = Color.rgb(172, 181, 203);
    private FrameLayout content;
    private LinearLayout bottomNav;
    private final Map<String, Button> navButtons = new LinkedHashMap<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(createShell());
        showScreen("Home");
    }

    private View createShell() {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(midnight);

        content = new FrameLayout(this);
        root.addView(content, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1
        ));

        bottomNav = new LinearLayout(this);
        bottomNav.setGravity(Gravity.CENTER);
        bottomNav.setPadding(dp(8), dp(8), dp(8), dp(8));
        bottomNav.setBackgroundColor(Color.rgb(9, 12, 25));
        root.addView(bottomNav, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(76)
        ));

        addNav("Home");
        addNav("Community");
        addNav("Market");
        addNav("Creator");
        addNav("Future");
        addNav("Dashboard");

        return root;
    }

    private void addNav(String label) {
        Button button = new Button(this);
        button.setText(label);
        button.setAllCaps(false);
        button.setTextSize(10);
        button.setTextColor(muted);
        button.setPadding(dp(4), 0, dp(4), 0);
        button.setBackground(round(Color.TRANSPARENT, dp(14), Color.TRANSPARENT));
        button.setOnClickListener(v -> showScreen(label));
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.MATCH_PARENT, 1);
        params.setMargins(dp(2), 0, dp(2), 0);
        bottomNav.addView(button, params);
        navButtons.put(label, button);
    }

    private void showScreen(String screen) {
        content.removeAllViews();
        for (Map.Entry<String, Button> entry : navButtons.entrySet()) {
            boolean active = entry.getKey().equals(screen);
            entry.getValue().setTextColor(active ? Color.rgb(32, 18, 4) : muted);
            entry.getValue().setBackground(active ? round(gold, dp(18), gold) : round(Color.TRANSPARENT, dp(14), Color.TRANSPARENT));
        }
        content.addView(buildScreen(screen));
    }

    private View buildScreen(String screen) {
        ScrollView scroll = new ScrollView(this);
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(dp(18), dp(26), dp(18), dp(26));
        scroll.addView(page);

        switch (screen) {
            case "Membership":
                header(page, "Membership", "Choose your access level and unlock creator, marketplace, and AI tools.");
                membershipCards(page);
                break;
            case "Community":
                header(page, "Community", "Feed, events, messages, member spaces, albums, and memories in one social hub.");
                postComposer(page);
                card(page, "Brian Ochieng", "Just launched my first creator channel and hit 300 subscribers this week.", "Creator Win");
                card(page, "Amara Diallo", "New marketplace collection is live. Handmade jewelry with member-only pricing.", "Marketplace");
                card(page, "Elite Team", "This weekend: creator livestream workshop and marketplace seller Q&A.", "Event");
                featureList(page, new String[][]{
                        {"Events", "RSVP to workshops, livestreams, business meetups, and creator sessions."},
                        {"Messages", "Private member chat, group conversations, and collaboration requests."},
                        {"Photo Albums", "Share launches, events, travel, product shoots, and community galleries."},
                        {"Memories", "Preserve life moments, milestones, stories, and member highlights."}
                });
                break;
            case "Market":
                header(page, "Marketplace", "Buy, sell, boost, and manage digital or physical products with seller tools.");
                quickStats(page, new String[][]{{"24", "Live items"}, {"12", "Orders"}, {"UGX", "Local pricing"}});
                productCard(page, "Creator Starter Kit", "Digital product", "UGX 35,000");
                productCard(page, "Trading Journal Template", "Resource", "UGX 20,000");
                productCard(page, "Elite Brand Hoodie", "Merchandise", "UGX 75,000");
                featureList(page, new String[][]{
                        {"Seller Dashboard", "Manage listings, inventory, orders, delivery status, and shop performance."},
                        {"Boosted Listings", "Promote products to members and creator audiences."},
                        {"Wallet", "Track purchases, donations, payouts, and local-currency transactions."}
                });
                break;
            case "Creator":
                header(page, "Creator Lab", "Channels, videos, live streams, analytics, collaborations, and AI-assisted production.");
                quickStats(page, new String[][]{{"1.2K", "Views"}, {"7", "Videos"}, {"3", "Collabs"}});
                featureList(page, new String[][]{
                        {"Channels", "Browse member channels, subscribe, watch videos, and follow creators."},
                        {"My Channel", "Publish videos, organize playlists, and manage your creator profile."},
                        {"Live Streams", "Start paid or free live sessions for members and buyers."},
                        {"Creator Analytics", "Track subscribers, earnings, views, watch time, and conversion."},
                        {"Collaborations", "Find partners, accept requests, and build projects together."}
                });
                break;
            case "Future":
                header(page, "Future Lab", "AI companions, dream journal, life legacy archive, memory palace, and shared experiences.");
                featureList(page, new String[][]{
                        {"AI Companions", "Create assistants for coaching, creativity, learning, and daily planning."},
                        {"Dream Journal", "Record dreams and generate meaning summaries."},
                        {"Life Legacy", "Preserve stories, memories, future messages, and personal archives."},
                        {"Memory Palace", "Organize important people, places, lessons, and moments."},
                        {"Shared Experiences", "Build collaborative memories, group reflections, and community stories."}
                });
                break;
            case "Dashboard":
                header(page, "Dashboard", "Your member identity, wallet, reputation, settings, orders, and account overview.");
                profileCard(page);
                quickStats(page, new String[][]{{"Gold", "Membership"}, {"UGX", "Wallet"}, {"94", "Reputation"}});
                featureList(page, new String[][]{
                        {"Wallet", "View balance, donations, orders, payouts, and transactions."},
                        {"Social Reputation", "See trust score, badges, reviews, member impact, and activity strength."},
                        {"Settings", "Manage account, privacy, notifications, membership, and security."},
                        {"Contact", "Reach Elite support, partnerships, or community management."}
                });
                break;
            case "About":
                header(page, "About Elite", "A premium social commerce and creator platform for members who build, learn, sell, and collaborate.");
                featureList(page, new String[][]{
                        {"Mission", "Help members create income, community, and long-term digital identity."},
                        {"Membership Model", "Bronze, Silver, Gold, and Platinum access across social, creator, market, and AI tools."},
                        {"Contact", "Support and partnerships stay close to the member experience."}
                });
                break;
            default:
                hero(page);
                quickStats(page, new String[][]{{"Social", "Community"}, {"Creator", "Tools"}, {"Market", "Commerce"}});
                sectionTitle(page, "Imported Website Features");
                featureList(page, new String[][]{
                        {"About", "Platform story, promise, and contact path."},
                        {"Membership", "Bronze, Silver, Gold, and Platinum tiers."},
                        {"Community", "Feed, events, messages, albums, memories, and community activity."},
                        {"Channels", "Video channels, livestreams, subscriptions, and my channel tools."},
                        {"Marketplace", "Items, orders, seller dashboard, local pricing, and boosted listings."},
                        {"Creator Lab", "Studio tools, analytics, collaborations, and publishing workflow."},
                        {"Future Lab", "AI companions, shared experiences, life legacy, dream journal, and memory palace."},
                        {"Dashboard", "Profile, wallet, social reputation, settings, and member overview."}
                });
                break;
        }

        return scroll;
    }

    private void hero(LinearLayout page) {
        LinearLayout box = panelBox();
        box.setPadding(dp(20), dp(24), dp(20), dp(24));
        TextView eyebrow = text("ELITE MEMBERS", 12, goldSoft, Typeface.BOLD);
        eyebrow.setLetterSpacing(0.14f);
        TextView title = text("Create. Connect. Earn.", 34, text, Typeface.BOLD);
        TextView subtitle = text("A premium mobile platform for creators, entrepreneurs, marketplace sellers, communities, and AI-powered member tools.", 15, muted, Typeface.NORMAL);
        box.addView(eyebrow);
        box.addView(title);
        box.addView(spacer(8));
        box.addView(subtitle);
        box.addView(spacer(18));
        Button cta = primaryButton("Start exploring");
        cta.setOnClickListener(v -> showScreen("Membership"));
        box.addView(cta);
        page.addView(box);
    }

    private void header(LinearLayout page, String title, String subtitle) {
        TextView eyebrow = text("ELITE MEMBERS", 12, goldSoft, Typeface.BOLD);
        eyebrow.setLetterSpacing(0.12f);
        page.addView(eyebrow);
        page.addView(text(title, 30, text, Typeface.BOLD));
        page.addView(spacer(6));
        page.addView(text(subtitle, 15, muted, Typeface.NORMAL));
        page.addView(spacer(18));
    }

    private void membershipCards(LinearLayout page) {
        String[][] tiers = {
                {"Bronze", "Start your private profile, feed, and community access.", "Free"},
                {"Silver", "Add marketplace tools, channels, and creator subscriptions.", "UGX 30k/mo"},
                {"Gold", "Unlock AI Lab, boosted listings, advanced creator analytics.", "UGX 75k/mo"},
                {"Platinum", "Full access, priority support, collaborations, and future lab.", "UGX 150k/mo"}
        };
        for (String[] tier : tiers) {
            LinearLayout box = panelBox();
            box.addView(text(tier[0], 22, tier[0].equals("Gold") ? goldSoft : text, Typeface.BOLD));
            box.addView(text(tier[1], 14, muted, Typeface.NORMAL));
            box.addView(spacer(8));
            box.addView(text(tier[2], 18, gold, Typeface.BOLD));
            page.addView(box);
            page.addView(spacer(12));
        }
    }

    private void quickStats(LinearLayout page, String[][] stats) {
        HorizontalScrollView scroll = new HorizontalScrollView(this);
        scroll.setHorizontalScrollBarEnabled(false);
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        for (String[] stat : stats) {
            LinearLayout box = panelBox();
            box.setMinimumWidth(dp(132));
            box.addView(text(stat[0], 22, goldSoft, Typeface.BOLD));
            box.addView(text(stat[1], 12, muted, Typeface.NORMAL));
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(dp(132), LinearLayout.LayoutParams.WRAP_CONTENT);
            params.setMargins(0, 0, dp(10), 0);
            row.addView(box, params);
        }
        scroll.addView(row);
        page.addView(scroll);
        page.addView(spacer(20));
    }

    private void postComposer(LinearLayout page) {
        LinearLayout box = panelBox();
        box.addView(text("Share an update", 18, text, Typeface.BOLD));
        box.addView(text("Post a win, product launch, collaboration idea, or community question.", 14, muted, Typeface.NORMAL));
        box.addView(spacer(10));
        box.addView(primaryButton("Create post"));
        page.addView(box);
        page.addView(spacer(14));
    }

    private void productCard(LinearLayout page, String title, String type, String price) {
        LinearLayout box = panelBox();
        box.addView(text(type, 12, goldSoft, Typeface.BOLD));
        box.addView(text(title, 20, text, Typeface.BOLD));
        box.addView(text(price, 18, gold, Typeface.BOLD));
        box.addView(spacer(8));
        box.addView(secondaryButton("View item"));
        page.addView(box);
        page.addView(spacer(12));
    }

    private void featureList(LinearLayout page, String[][] features) {
        for (String[] feature : features) {
            card(page, feature[0], feature[1], "Open");
        }
    }

    private void card(LinearLayout page, String title, String description, String tag) {
        LinearLayout box = panelBox();
        box.addView(text(tag, 12, goldSoft, Typeface.BOLD));
        box.addView(text(title, 20, text, Typeface.BOLD));
        box.addView(text(description, 14, muted, Typeface.NORMAL));
        page.addView(box);
        page.addView(spacer(12));
    }

    private void profileCard(LinearLayout page) {
        LinearLayout box = panelBox();
        box.addView(text("Trader Derick Asiimwe", 22, text, Typeface.BOLD));
        box.addView(text("Gold Member", 15, goldSoft, Typeface.BOLD));
        box.addView(text("Creator, marketplace seller, and Elite community builder.", 14, muted, Typeface.NORMAL));
        page.addView(box);
        page.addView(spacer(14));
    }

    private void sectionTitle(LinearLayout page, String title) {
        page.addView(text(title, 22, text, Typeface.BOLD));
        page.addView(spacer(12));
    }

    private LinearLayout panelBox() {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(16), dp(16), dp(16), dp(16));
        box.setBackground(round(panel, dp(22), Color.rgb(54, 62, 103)));
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.setMargins(0, 0, 0, dp(12));
        box.setLayoutParams(params);
        return box;
    }

    private TextView text(String value, int sp, int color, int style) {
        TextView view = new TextView(this);
        view.setText(value);
        view.setTextSize(sp);
        view.setTextColor(color);
        view.setTypeface(Typeface.DEFAULT, style);
        view.setLineSpacing(dp(2), 1.0f);
        return view;
    }

    private Button primaryButton(String label) {
        Button button = new Button(this);
        button.setText(label);
        button.setAllCaps(false);
        button.setTextColor(Color.rgb(32, 18, 4));
        button.setTextSize(15);
        button.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        button.setBackground(round(gold, dp(18), gold));
        button.setPadding(dp(14), dp(8), dp(14), dp(8));
        return button;
    }

    private Button secondaryButton(String label) {
        Button button = primaryButton(label);
        button.setTextColor(goldSoft);
        button.setBackground(round(Color.TRANSPARENT, dp(18), gold));
        return button;
    }

    private View spacer(int height) {
        View view = new View(this);
        view.setLayoutParams(new LinearLayout.LayoutParams(1, dp(height)));
        return view;
    }

    private GradientDrawable round(int color, int radius, int strokeColor) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(color);
        drawable.setCornerRadius(radius);
        if (strokeColor != Color.TRANSPARENT) {
            drawable.setStroke(dp(1), strokeColor);
        }
        return drawable;
    }

    private int dp(int value) {
        return (int) (value * getResources().getDisplayMetrics().density + 0.5f);
    }
}
