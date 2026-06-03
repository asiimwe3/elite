const screens = {
  home: `
    <section class="panel hero">
      <p class="eyebrow">Elite Members</p>
      <h2 class="title">Create. Connect. Earn.</h2>
      <p class="copy">A premium mobile platform for creators, entrepreneurs, marketplace sellers, communities, and AI-powered member tools.</p>
      <button class="cta" data-jump="members">Start exploring</button>
    </section>
    <div class="row">
      <div class="stat"><strong>Social</strong><span>Community</span></div>
      <div class="stat"><strong>Creator</strong><span>Tools</span></div>
      <div class="stat"><strong>Market</strong><span>Commerce</span></div>
    </div>
    <article class="panel"><p class="tag">Open</p><h3>Membership</h3><p>Upgrade from bronze to platinum for deeper platform access.</p></article>
    <article class="panel"><p class="tag">Open</p><h3>Creator Channels</h3><p>Watch videos, subscribe to channels, and join live streams.</p></article>
    <article class="panel"><p class="tag">Open</p><h3>AI Future Lab</h3><p>Companions, memories, shared experiences, and legacy tools.</p></article>
  `,
  members: `
    <p class="eyebrow">Elite Members</p>
    <h2 class="title">Membership</h2>
    <p class="copy">Choose your access level and unlock creator, marketplace, and AI tools.</p>
    <article class="panel"><h3>Bronze</h3><p>Start your private profile, feed, and community access.</p><span class="price">Free</span></article>
    <article class="panel"><h3>Silver</h3><p>Add marketplace tools, channels, and creator subscriptions.</p><span class="price">UGX 30k/mo</span></article>
    <article class="panel"><h3>Gold</h3><p>Unlock AI Lab, boosted listings, advanced creator analytics.</p><span class="price">UGX 75k/mo</span></article>
    <article class="panel"><h3>Platinum</h3><p>Full access, priority support, collaborations, and future lab.</p><span class="price">UGX 150k/mo</span></article>
  `,
  feed: `
    <p class="eyebrow">Elite Members</p>
    <h2 class="title">Elite Feed</h2>
    <p class="copy">Community posts, creator updates, events, and member wins.</p>
    <article class="panel"><h3>Share an update</h3><p>Post a win, product launch, collaboration idea, or community question.</p><button class="cta">Create post</button></article>
    <article class="panel"><p class="tag">Creator Win</p><h3>Brian Ochieng</h3><p>Just launched my first creator channel and hit 300 subscribers this week.</p></article>
    <article class="panel"><p class="tag">Marketplace</p><h3>Amara Diallo</h3><p>New marketplace collection is live with member-only pricing.</p></article>
  `,
  market: `
    <p class="eyebrow">Elite Members</p>
    <h2 class="title">Marketplace</h2>
    <p class="copy">Buy, sell, boost, and manage digital or physical products.</p>
    <div class="row"><div class="stat"><strong>24</strong><span>Live items</span></div><div class="stat"><strong>12</strong><span>Orders</span></div><div class="stat"><strong>UGX</strong><span>Local pricing</span></div></div>
    <article class="panel"><p class="tag">Digital product</p><h3>Creator Starter Kit</h3><span class="price">UGX 35,000</span></article>
    <article class="panel"><p class="tag">Resource</p><h3>Trading Journal Template</h3><span class="price">UGX 20,000</span></article>
    <article class="panel"><p class="tag">Merchandise</p><h3>Elite Brand Hoodie</h3><span class="price">UGX 75,000</span></article>
  `,
  creator: `
    <p class="eyebrow">Elite Members</p>
    <h2 class="title">Creator Studio</h2>
    <p class="copy">Channels, videos, live streams, analytics, collaborations, and AI-assisted production.</p>
    <div class="row"><div class="stat"><strong>1.2K</strong><span>Views</span></div><div class="stat"><strong>7</strong><span>Videos</span></div><div class="stat"><strong>3</strong><span>Collabs</span></div></div>
    <article class="panel"><p class="tag">Open</p><h3>Upload Video</h3><p>Publish lessons, stories, or product demos.</p></article>
    <article class="panel"><p class="tag">Open</p><h3>Go Live</h3><p>Start a paid or free live session.</p></article>
    <article class="panel"><p class="tag">Open</p><h3>Analytics</h3><p>Track subscribers, earnings, and watch time.</p></article>
  `,
  ai: `
    <p class="eyebrow">Elite Members</p>
    <h2 class="title">AI Lab</h2>
    <p class="copy">AI companions, dream journal, life legacy archive, memory palace, and shared experiences.</p>
    <article class="panel"><p class="tag">Open</p><h3>Create AI Companion</h3><p>Build a friendly assistant that learns your goals.</p></article>
    <article class="panel"><p class="tag">Open</p><h3>Dream Journal</h3><p>Record dreams and generate meaning summaries.</p></article>
    <article class="panel"><p class="tag">Open</p><h3>Life Legacy</h3><p>Preserve stories, memories, and future messages.</p></article>
  `,
  profile: `
    <p class="eyebrow">Elite Members</p>
    <h2 class="title">Profile</h2>
    <p class="copy">Your member identity, wallet, reputation, and account settings.</p>
    <article class="panel"><h3>Trader Derick Asiimwe</h3><p class="tag">Gold Member</p><p>Creator, marketplace seller, and Elite community builder.</p></article>
    <article class="panel"><p class="tag">Open</p><h3>Wallet</h3><p>View balance, donations, orders, and transactions.</p></article>
    <article class="panel"><p class="tag">Open</p><h3>Settings</h3><p>Manage account, privacy, notifications, and membership.</p></article>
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
