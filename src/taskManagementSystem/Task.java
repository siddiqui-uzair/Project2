package taskManagementSystem;

		public class Task {
			
			private int id;
			private String name;
			private String description;
			

			public Task(int id, String name) {
			        this.id = id;
			        this.name = name;
			}
			
		    public Task(int id, String name, String description) {
			        this(id, name);  
			        this.description = description;
		    }
			    

			public int getId() {
			        return id;
			}
			    
			public String getName() {
			        return name;
			}
			    

			public String getDescription() {
			        return description;
			}
			    
			@Override
			public String toString() {
			return "Task (Id = " + id + ", name = " + name + ", description = " + description + ")";
			}
		}
			   
		
