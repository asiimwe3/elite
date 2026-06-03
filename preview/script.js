const featurePanels = (items) => items.map(([title, body, tag = "Open"]) => `
  <article class="panel">
    <p class="tag">${tag}</p>
    <h3>${title}</h3>
    <p>${body}</p>
  </article>
`).join("");

const screens = {
  home: `
    <section class="panel hero">
      <p class="eyebrow">Elite Members</p>
      <h2 class="title">Create. Connect. Earn.</h2>
      <p class="copy">A premium mobile platform for creators, entrepreneurs, marketplace sellers, communities, and AI-powered member tools.</p>
      <button class="cta" data-jump="community">Start exploring</button>
    </section>
    <div class="row">
      <div class="stat"><strong>Social</strong><span>Community</span></div>
      <div class="stat"><strong>Creator</strong><span>Tools</span></div>
      <div class="stat"><strong>Market</strong><span>Commerce</span></div>
    </div>
    ${featurePanels([
      ["About", "Platform story, promise, and contact path imported from the public website."],
      ["Membership", "Bronze, Silver, Gold, and Platinum tiers with access rules."],
      ["Community", "Feed, events, messages, photo albums, memories, and community activity."],
      ["Channels", "Video channels, livestreams, subscriptions, and my channel tools."],
      ["Marketplace", "Items, orders, seller dashboard, local pricing, wallet, and boosted listings."],
      ["Creator Lab", "Studio tools, analytics, collaborations, and publishing workflow."],
      ["Future Lab", "AI companions, shared experiences, life legacy, dream journal, and memory palace."],
      ["Dashboard", "Profile, wallet, social reputation, settings, and member overview."]
    ])}
  `,
  community: `
    <p class="eyebrow">Elite Members</p>
    <h2 class="title">Community</h2>
    <p class="copy">Feed, events, messages, member spaces, albums, and memories in one social hub.</p>
    <article class="panel"><h3>Share an update</h3><p>Post a win, product launch, collaboration idea, or community question.</p><button class="cta">Create post</button></article>
    <article class="panel"><p class="tag">Creator Win</p><h3>Brian Ochieng</h3><p>Just launched my first creator channel and hit 300 subscribers this week.</p></article>
    <article class="panel"><p class="tag">Marketplace</p><h3>Amara Diallo</h3><p>New marketplace collection is live with member-only pricing.</p></article>
    ${featurePanels([
      ["Events", "RSVP to workshops, livestreams, business meetups, and creator sessions."],
      ["Messages", "Private member chat, group conversations, and collaboration requests."],
      ["Photo Albums", "Share launches, events, travel, product shoots, and community galleries."],
      ["Memories", "Preserve life moments, milestones, stories, and member highlights."]
    ])}
  `,
  market: `
    <p class="eyebrow">Elite Members</p>
    <h2 class="title">Marketplace</h2>
    <p class="copy">Buy, sell, boost, and manage digital or physical products with seller tools.</p>
    <div class="row"><div class="stat"><strong>24</strong><span>Live items</span></div><div class="stat"><strong>12</strong><span>Orders</span></div><div class="stat"><strong>UGX</strong><span>Local pricing</span></div></div>
    <article class="panel"><p class="tag">Digital product</p><h3>Creator Starter Kit</h3><span class="price">UGX 35,000</span></article>
    <article class="panel"><p class="tag">Resource</p><h3>Trading Journal Template</h3><span class="price">UGX 20,000</span></article>
    <article class="panel"><p class="tag">Merchandise</p><h3>Elite Brand Hoodie</h3><span class="price">UGX 75,000</span></article>
    ${featurePanels([
      ["Seller Dashboard", "Manage listings, inventory, orders, delivery status, and shop performance."],
      ["Boosted Listings", "Promote products to members and creator audiences."],
      ["Wallet", "Track purchases, donations, payouts, and local-currency transactions."]
    ])}
  `,
  creator: `
    <p class="eyebrow">Elite Members</p>
    <h2 class="title">Creator Lab</h2>
    <p class="copy">Channels, videos, live streams, analytics, collaborations, and AI-assisted production.</p>
    <div class="row"><div class="stat"><strong>1.2K</strong><span>Views</span></div><div class="stat"><strong>7</strong><span>Videos</span></div><div class="stat"><strong>3</strong><span>Collabs</span></div></div>
    ${featurePanels([
      ["Channels", "Browse member channels, subscribe, watch videos, and follow creators."],
      ["My Channel", "Publish videos, organize playlists, and manage your creator profile."],
      ["Live Streams", "Start paid or free live sessions for members and buyers."],
      ["Creator Analytics", "Track subscribers, earnings, views, watch time, and conversion."],
      ["Collaborations", "Find partners, accept requests, and build projects together."]
    ])}
  `,
  future: `
    <p class="eyebrow">Elite Members</p>
    <h2 class="title">Future Lab</h2>
    <p class="copy">AI companions, dream journal, life legacy archive, memory palace, and shared experiences.</p>
    ${featurePanels([
      ["AI Companions", "Create assistants for coaching, creativity, learning, and daily planning."],
      ["Dream Journal", "Record dreams and generate meaning summaries."],
      ["Life Legacy", "Preserve stories, memories, future messages, and personal archives."],
      ["Memory Palace", "Organize important people, places, lessons, and moments."],
      ["Shared Experiences", "Build collaborative memories, group reflections, and community stories."]
    ])}
  `,
  dashboard: `
    <p class="eyebrow">Elite Members</p>
    <h2 class="title">Dashboard</h2>
    <p class="copy">Your member identity, wallet, reputation, settings, orders, and account overview.</p>
    <article class="panel"><h3>Trader Derick Asiimwe</h3><p class="tag">Gold Member</p><p>Creator, marketplace seller, and Elite community builder.</p></article>
    <div class="row"><div class="stat"><strong>Gold</strong><span>Membership</span></div><div class="stat"><strong>UGX</strong><span>Wallet</span></div><div class="stat"><strong>94</strong><span>Reputation</span></div></div>
    ${featurePanels([
      ["Wallet", "View balance, donations, orders, payouts, and transactions."],
      ["Social Reputation", "See trust score, badges, reviews, member impact, and activity strength."],
      ["Settings", "Manage account, privacy, notifications, membership, and security."],
      ["Contact", "Reach Elite support, partnerships, or community management."]
    ])}
  `
};

const content = document.querySelector("#content");
const tabs = [...document.querySelectorAll(".tab")];

function render(screen) {
  content.innerHTML = screens[screen];
  tabs.forEach((tab) => tab.classList.toggle("active", tab.dataset.screen === screen));
  content.scrollTop = 0;
}

document.addEventListener("click", (event) => {
  const tab = event.target.closest("[data-screen]");
  const jump = event.target.closest("[data-jump]");
  if (tab) render(tab.dataset.screen);
  if (jump) render(jump.dataset.jump);
});

render("home");
